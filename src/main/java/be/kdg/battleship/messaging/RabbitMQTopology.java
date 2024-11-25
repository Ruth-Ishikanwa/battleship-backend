package be.kdg.battleship.messaging;



import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;


@Configuration
@Profile("!test")
public class RabbitMQTopology {


    // Queues
    public static final String LANDSIDE_DELIVERIES_QUEUE = "landside_deliveries";
    public static final String WAREHOUSE_EVENTS_QUEUE = "warehouse_events_queue";
    public static final String CREATE_PURCHASE_ORDERS_QUEUE = "create_purchase_orders_queue";
    public static final String FULFILLED_PURCHASE_ORDERS_QUEUE = "fulfilled_purchase_orders_queue";
    public static final String SHIPPING_ORDER_QUEUE = "shipping_order_queue";


    // Exchanges
    public static final String WEIGHBRIDGE_DEPARTURES = "weighbridge_departures";
    public static final String WAREHOUSE_EVENTS_FAN_OUT = "warehouse_events";
    public static final String PURCHASE_ORDERS = "purchase_orders";
    public static final String SHIPPING_ORDER_COMMANDS = "shipping_order_commands";


    @Bean
    Queue weighbridgeDepartureQueue() {
        return new Queue(WEIGHBRIDGE_DEPARTURES, false);
    }

    @Bean
    DirectExchange landsideDeliveriesExchange() {
        return new DirectExchange(LANDSIDE_DELIVERIES_QUEUE);
    }




    @Bean
    FanoutExchange warehouseEventsExchange() {
        return new FanoutExchange(WAREHOUSE_EVENTS_FAN_OUT);
    }

    @Bean
    Queue warehouseEventsQueue() {
        return new Queue(WAREHOUSE_EVENTS_QUEUE);
    }


    @Bean
    TopicExchange purchaseOrderExchange() {
        return new TopicExchange(PURCHASE_ORDERS);
    }

    @Bean
    Queue purchaseOrderCreatedQueue() {
        return new Queue(CREATE_PURCHASE_ORDERS_QUEUE);
    }

    @Bean
    Queue purchaseOrderFulfilledQueue() {
        return new Queue(FULFILLED_PURCHASE_ORDERS_QUEUE);
    }



    @Bean
    DirectExchange shippingOrderExchange() {
        return new DirectExchange(SHIPPING_ORDER_COMMANDS);
    }

    @Bean
    Queue shippingOrderQueue() {
        return new Queue(SHIPPING_ORDER_QUEUE);
    }

    @Bean
    Binding bindShippingOrderCommandExchangeToShippingOrderCommandQueue(
            Queue shippingOrderQueue,
            DirectExchange shippingOrderExchange
    ){
        return BindingBuilder
                .bind(shippingOrderQueue)
                .to(shippingOrderExchange)
                .with(SHIPPING_ORDER_COMMANDS);
    }


    @Bean
    Binding bindPurchaseOrderCommandExchangeToPurchaseOrderCommandQueue(
            Queue purchaseOrderCreatedQueue,
            TopicExchange purchaseOrderExchange
    ){
        return BindingBuilder
                .bind(purchaseOrderCreatedQueue)
                .to(purchaseOrderExchange)
                .with("purchase_orders.create");
    }

    @Bean
    Binding bindPurchaseOrderFulfilledEventExchangeToPurchaseOrderCommandQueue(
            Queue purchaseOrderFulfilledQueue,
            TopicExchange purchaseOrderExchange
    ){
        return BindingBuilder
                .bind(purchaseOrderFulfilledQueue)
                .to(purchaseOrderExchange)
                .with("purchase_orders.fulfilled");
    }




    @Bean
    Binding bindLandsideDeliveriesExchangeToWeighbridgeDeparturesQueue(
            Queue weighbridgeDepartureQueue,
            DirectExchange landsideDeliveriesExchange
    ){
        return BindingBuilder
                .bind(weighbridgeDepartureQueue)
                .to(landsideDeliveriesExchange)
                .with(WEIGHBRIDGE_DEPARTURES);
    }

    @Bean
    Binding bindWarehouseEventsExchangeToWarehouseActivitesQueue(
            Queue warehouseEventsQueue,
            FanoutExchange warehouseEventsExchange
    ){
        return BindingBuilder.bind(warehouseEventsQueue).to(warehouseEventsExchange);
    }


    @Bean
    RabbitTemplate rabbitTemplate(final ConnectionFactory connectionFactory, ObjectMapper mapper) {
        final var rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(producerJackson2MessageConverter(mapper));
        return rabbitTemplate;
    }


    @Bean
    Jackson2JsonMessageConverter producerJackson2MessageConverter(ObjectMapper mapper) {
        mapper.registerModule(new JavaTimeModule());
        return  new Jackson2JsonMessageConverter(mapper);
    }


}

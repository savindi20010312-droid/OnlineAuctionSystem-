package com.auction.ejb;

import jakarta.ejb.Stateless;
import jakarta.annotation.Resource;
import jakarta.jms.*;

@Stateless
public class AuctionManagerBean {

    @Resource(lookup = "jms/auctionQueue")
    private Queue auctionQueue;

    @Resource(lookup = "jms/__defaultConnectionFactory")
    private ConnectionFactory connectionFactory;

    public void notifyBid(String item, String bidder, double amount) {
        try (JMSContext context = connectionFactory.createContext()) {
            TextMessage message = context.createTextMessage(bidder + " bid $" + amount + " on " + item);
            context.createProducer().send(auctionQueue, message);
        }
    }
}

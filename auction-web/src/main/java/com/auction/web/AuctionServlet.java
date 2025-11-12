package com.auction.web;

import com.auction.ejb.AuctionManagerBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/bid")
public class AuctionServlet extends HttpServlet {

    @Inject
    private AuctionManagerBean auctionManager;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String item = req.getParameter("item");
        String bidder = req.getParameter("bidder");
        double amount = Double.parseDouble(req.getParameter("amount"));

        auctionManager.notifyBid(item, bidder, amount);

        PrintWriter out = resp.getWriter();
        out.println("Bid submitted successfully!");
    }
}

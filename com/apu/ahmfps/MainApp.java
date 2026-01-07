package com.apu.ahmfps;

import javax.swing.*;

import com.apu.ahmfps.controller.LoginController;

public class MainApp {
	
    public static void main(String[] args) {
        // Create the main JFrame
        JFrame frame = new JFrame("Swing with Routes Example");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Router router = new Router(frame);
        LoginController loginController = new LoginController();

        //registration section
        router.registerRoute("LoginRegister", new LoginRegister(router, true, loginController));
        router.registerRoute("Dashboard", new Dashboard(router));


        
        // initialize to the data structure
        router.navigateTo("LoginRegister");
        // router.navigateTo("Dashboard");
        
        
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        frame.setUndecorated(true);
        frame.setVisible(true);

    }
}

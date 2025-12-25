/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.businessservice;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.Stateless;
import javax.websocket.ClientEndpoint;
import javax.websocket.CloseReason;
import javax.websocket.ContainerProvider;
import javax.websocket.DeploymentException;
import javax.websocket.OnClose;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.WebSocketContainer;

/**
 *
 * @author AhmedEssam <ahmedEssam.com>
 */
@Stateless
@ClientEndpoint
public class WebsocketServiceImple {

    private Session userSession = null;
    
    
 
    @OnOpen
    public void onOpen(Session userSession) {
        System.out.println("opening websocket");
        this.userSession = userSession;
    }

    @OnClose
    public void onClose(Session userSession, CloseReason reason) {
        System.out.println("closing websocket");
        this.userSession = null;
    }

    
    
    public void sendOrder(Integer filterId, Integer orderId) {
        try {
            String endpointURI = "ws://localhost:9090/ws/order?filterId=" + filterId.toString();
            WebSocketContainer container = ContainerProvider.getWebSocketContainer();
            container.connectToServer(this, new URI(endpointURI));
            this.userSession.getBasicRemote().sendText(orderId.toString());
        } catch (URISyntaxException ex) {
            Logger.getLogger(WebsocketServiceImple.class.getName()).log(Level.SEVERE, null, ex);
        } catch (DeploymentException ex) {
            Logger.getLogger(WebsocketServiceImple.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(WebsocketServiceImple.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
    
       public void sendNotification(Integer filterId, Integer eventId) {
        try {
            String endpointURI = "ws://localhost:9090/ws/notifications?filterId=" + filterId.toString();
            WebSocketContainer container = ContainerProvider.getWebSocketContainer();
            container.connectToServer(this, new URI(endpointURI));
            this.userSession.getAsyncRemote().sendText(eventId.toString());
           

        } catch (URISyntaxException ex) {
            Logger.getLogger(WebsocketServiceImple.class.getName()).log(Level.SEVERE, null, ex);
        } catch (DeploymentException ex) {
            Logger.getLogger(WebsocketServiceImple.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(WebsocketServiceImple.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

}

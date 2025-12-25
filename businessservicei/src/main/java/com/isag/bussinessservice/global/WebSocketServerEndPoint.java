/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.bussinessservice.global;

import java.io.IOException;
import javax.enterprise.context.ApplicationScoped;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;

/**
 *
 * @author Lenovo
 */
@ApplicationScoped
@ServerEndpoint("/order?filterId={filter}")
public class WebSocketServerEndPoint {
   
    
    private Session session ;
    
    @OnOpen
    public void onCreateSession(Session session){
      this.session = session ;
    }
    
     @OnMessage
    public void onMessage(String msg) throws IOException{
      System.out.print("message :" + msg);
      if(this.session != null && this.session.isOpen()){
        this.session.getBasicRemote().sendText("from server msg");
      }
    }
}

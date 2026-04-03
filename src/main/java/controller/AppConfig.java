package controller;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
//import java.util.HashSet;
//import java.util.Set;


@ApplicationPath("/api")
public class AppConfig extends Application {
	/*@Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new HashSet<>();
        
        resources.add(SeanceController.class); 
        resources.add(HelloController.class); 
        resources.add(ClientController.class); 


        return resources;
    }*/
}

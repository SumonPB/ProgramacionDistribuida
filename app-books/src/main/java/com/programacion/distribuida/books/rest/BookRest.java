package com.programacion.distribuida.books.rest;

import com.programacion.distribuida.books.dtos.BookDto;
import com.programacion.distribuida.books.services.impl.BoockServiceImpl;
import com.programacion.distribuida.books.services.interfaces.BookService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BookRest {
    final BookService bookRespository;


    @Inject
    public BookRest(BoockServiceImpl bookRespository){
        this.bookRespository = bookRespository;
    }

    @GET
    public List<BookDto> findAll(){
        return  bookRespository.findAll();
    }

    @GET
    @Path("/{isbn}")
    public BookDto getById(@PathParam("isbn") String isbn){
        return bookRespository.findByIsbn(isbn);
    }

//    @GET
//    @Path("/test")
//    public String test(){
//        Stork stork = Stork.getInstance();
//        //-- imprimir el contenido del registro de stork
//        Map<String, Service> services = stork.getServices();
//
//        services.forEach((name,service)->{
//            System.out.println("-------------------------");
//            System.out.println("Service: " + name);
//            System.out.println("Service: " + service);
//            service.getInstances()
//                    .subscribe()
//                    .with(list->{
//                        for (var it: list) {
//                            System.out.println("Instance: " + it+":"+it.getPort());
//                        }
//                    });
//        });
//
//        Service service = stork.getService("app-authors");
//        List<ServiceInstance> instances = service.getInstances().await().indefinitely();
//
//        ServiceInstance serviceInstance = service.getLoadBalancer()
//                .selectServiceInstance(instances);
//
//        System.out.println("Selected instance: " + serviceInstance.getHost() + ":" + serviceInstance.getPort());
//
//        return "Test";
//    }






}

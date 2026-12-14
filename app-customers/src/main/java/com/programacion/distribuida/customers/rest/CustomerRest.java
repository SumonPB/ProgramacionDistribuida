        package com.programacion.distribuida.customers.rest;

        import com.programacion.distribuida.customers.db.Customer;
        import com.programacion.distribuida.customers.repo.CustomerRepository;
        import jakarta.inject.Inject;
        import jakarta.ws.rs.*;
        import jakarta.ws.rs.core.MediaType;
        import jakarta.ws.rs.core.Response;
        import org.eclipse.microprofile.config.inject.ConfigProperty;

        import java.util.List;

        @Path("/customers")
        @Produces(MediaType.APPLICATION_JSON)
        @Consumes(MediaType.APPLICATION_JSON)
        public class CustomerRest {

            @Inject
            @ConfigProperty(name = "quarkus.http.port")
            int ServerPort;


            final CustomerRepository customerRepository;

            @Inject
            public CustomerRest(CustomerRepository customerRepository){
                this.customerRepository = customerRepository;
            }

            @GET
            public List<Customer> getAll() {
                System.out.println("getAll ejecutado en puerto: " + ServerPort);
                return customerRepository.listAll();
            }

            @GET
            @Path("/{id}")
            public Response getById(@PathParam("id") Integer id){
                return customerRepository.findByIdOptional(id)
                        .map(author -> Response.ok(author).build())
                        .orElse(Response.status(Response.Status.NOT_FOUND).build());
            }


        }

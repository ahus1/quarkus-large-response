package org.acme;

import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.groups.UniRepeat;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.LinkedList;
import java.util.List;
import java.util.function.Supplier;

@Path("/hello")
public class GreetingResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<String> hello() {
        List<String> list = new LinkedList<String>();
        for (int i = 0; i < 10000000; i++) {
            list.add("Hello " + i);
        }
        return list;
    }
}

package com.example.services;

import com.example.PersistenceManager;
import com.example.models.Competitor;
import com.example.models.CompetitorDTO;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import org.json.simple.JSONObject;

@Path("/competitors")
@Produces(MediaType.APPLICATION_JSON)
public class CompetitorService {

    @PersistenceContext(unitName = "CompetitorsPU")
    EntityManager entityManager;

    @PostConstruct
    public void init() {
        try {
            entityManager = PersistenceManager.getInstance()
                    .getEntityManagerFactory()
                    .createEntityManager();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GET
    @Path("/get")
    public Response getAll() {

        Query q = entityManager.createQuery(
                "select u from Competitor u order by u.surname ASC");

        List<Competitor> competitors = q.getResultList();

        return Response.status(200)
                .header("Access-Control-Allow-Origin", "*")
                .entity(competitors)
                .build();
    }

    @POST
    @Path("/add")
    public Response createCompetitor(CompetitorDTO competitor) {

        JSONObject rta = new JSONObject();

        Competitor c = new Competitor();

        c.setName(competitor.getName());
        c.setSurname(competitor.getSurname());
        c.setAge(competitor.getAge());
        c.setTelephone(competitor.getTelephone());
        c.setCellphone(competitor.getCellphone());
        c.setAddress(competitor.getAddress());
        c.setCity(competitor.getCity());
        c.setCountry(competitor.getCountry());
        c.setPassword(competitor.getPassword());
        c.setWinner(false);

        try {
            entityManager.getTransaction().begin();
            entityManager.persist(c);
            entityManager.getTransaction().commit();

            entityManager.refresh(c);

            rta.put("competitor_id", c.getId());

        } catch (Throwable t) {

            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }

            t.printStackTrace();
        }

        return Response.status(200)
                .header("Access-Control-Allow-Origin", "*")
                .entity(rta)
                .build();
    }

    @POST
    @Path("/login")
    public Response login(CompetitorDTO competitor) {

        Query q = entityManager.createQuery(
                "select u from Competitor u where u.address=:correo and u.password=:pass");

        q.setParameter("correo", competitor.getAddress());
        q.setParameter("pass", competitor.getPassword());

        List<Competitor> result = q.getResultList();

        if (result.isEmpty()) {
            throw new WebApplicationException(401);
        }

        return Response.status(200)
                .entity(result.get(0))
                .build();
    }
}
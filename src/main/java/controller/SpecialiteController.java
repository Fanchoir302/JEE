package controller;

import java.util.ArrayList;

import DAO.SpecialiteDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;

@Path("/specialites")
public class SpecialiteController {
	@GET
	public ArrayList<String> listerSpecialite(@Context HttpServletRequest request) {
        return SpecialiteDAO.listerSpecialites();
    }
}

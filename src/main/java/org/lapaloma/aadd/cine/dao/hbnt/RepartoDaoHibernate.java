package org.lapaloma.aadd.cine.dao.hbnt;

import org.hibernate.Session;
import org.hibernate.query.MutationQuery;
import org.lapaloma.aadd.cine.dao.IRepartoDAO;
import org.lapaloma.aadd.cine.gestores.GestorSesionesHibernate;

public class RepartoDaoHibernate implements IRepartoDAO {

	@Override
	public void borrarRepartoActor(Integer idActor)   throws Exception{
		Session sesion = GestorSesionesHibernate.getCurrentSession();

		// Borrado de Repartos de un Actor
		String sentenciaBorradoRepartosHQL = "DELETE FROM Reparto r WHERE r.actor.identificador = :identificador";
		MutationQuery senteciaBorradoRepartos = sesion.createMutationQuery(sentenciaBorradoRepartosHQL);
		senteciaBorradoRepartos.setParameter("identificador", idActor);
		senteciaBorradoRepartos.executeUpdate();
	}

	@Override
	public void borrarRepartoPelicula(Integer idPelicula)   throws Exception{
		Session sesion = GestorSesionesHibernate.getCurrentSession();

		// Borrado de Repartos de una Película
		String sentenciaBorradoRepartosHQL = "DELETE FROM Reparto r WHERE r.pelicula.identificador = :identificador";
		MutationQuery senteciaBorradoRepartos = sesion.createMutationQuery(sentenciaBorradoRepartosHQL);
		senteciaBorradoRepartos.setParameter("identificador", idPelicula);
		senteciaBorradoRepartos.executeUpdate();
	}

	@Override
	public void borrarRepartoPeliculasDirector(Integer idDirector) throws Exception {
		Session sesion = GestorSesionesHibernate.getCurrentSession();

		//Borrado de Repartos de películas un director
		String sentenciaBorradoRepartosHQL = "DELETE FROM Reparto r WHERE r.pelicula.director.identificador = :identificador";
		MutationQuery senteciaBorradoRepartos = sesion.createMutationQuery(sentenciaBorradoRepartosHQL);
		senteciaBorradoRepartos.setParameter("identificador", idDirector);
		senteciaBorradoRepartos.executeUpdate();
		
	}

	@Override
	public void borrarRepartoReferenciasPais(Integer idPais) throws Exception {
		Session sesion = GestorSesionesHibernate.getCurrentSession();

		// Borrado de repartos en los que la localización de la película es en el país a borrar
		// Borrado de repartos en los que el país de nacimiento del actor es en el país a borrar
		// Borrado de repartos en los que el país de nacimiento del director de la película es en el país a borrar
		String sentenciaBorradoRepartosPaisHQL = """
				DELETE FROM Reparto r 
				WHERE (r.pelicula.paisLocalizacion.identificador = :identificador
						OR r.actor.pais.identificador = :identificador
						OR r.pelicula.director.pais.identificador = :identificador)
				""";
		MutationQuery senteciaBorradoRepartosPais = sesion.createMutationQuery(sentenciaBorradoRepartosPaisHQL);
		senteciaBorradoRepartosPais.setParameter("identificador", idPais);
		senteciaBorradoRepartosPais.executeUpdate();
		
	}

	@Override
	public void borrarRepartoReferenciasContinente(String codigoContinente) throws Exception {
		Session sesion = GestorSesionesHibernate.getCurrentSession();

		// Borrado de repartos en los que la localización de la película es en un país del continente a borrar
		// Borrado de repartos en los que el país de nacimiento del actor es en un país del continente a borrar
		// Borrado de repartos en los que el país de nacimiento del director de la película es en un país del continente a borrar
		String sentenciaBorradoRepartosPaisHQL = """
				DELETE FROM Reparto r 
				WHERE (r.pelicula.paisLocalizacion.continente.codigo = :codigo
						OR r.actor.pais.continente.codigo = :codigo
						OR r.pelicula.director.pais.continente.codigo = :codigo)
				""";
		MutationQuery senteciaBorradoRepartosPais = sesion.createMutationQuery(sentenciaBorradoRepartosPaisHQL);
		senteciaBorradoRepartosPais.setParameter("codigo", codigoContinente);
		senteciaBorradoRepartosPais.executeUpdate();
		
	}

}

package org.lapaloma.aadd.cine.dao;

public interface IRepartoDAO {
	void borrarRepartoActor(Integer idActor)   throws Exception;
	void borrarRepartoPelicula(Integer idPelicula)   throws Exception;
	void borrarRepartoPeliculasDirector(Integer idDirector)   throws Exception;
	void borrarRepartoReferenciasPais(Integer idPais)   throws Exception;
	void borrarRepartoReferenciasContinente(String codigoContinente)   throws Exception;
}

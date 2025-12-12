package com.angel.sceenmatch;

import com.angel.sceenmatch.model.DatosEpisodio;
import com.angel.sceenmatch.model.DatosSerie;
import com.angel.sceenmatch.model.DatosTemporada;
import com.angel.sceenmatch.principal.EjemploStreams;
import com.angel.sceenmatch.principal.Principal;
import com.angel.sceenmatch.service.ConsumoAPI;
import com.angel.sceenmatch.service.ConvierteDatos;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class SceenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SceenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        Principal principal = new Principal();
        principal.muestraElMenu();

        //Líneas de ejemplo para mostrar el funcionamiento de los streams para colecciones de datos y algunas operaciones
        //lambda
//        EjemploStreams ejemploStreams = new EjemploStreams();
//        ejemploStreams.muestraEjemplo();
    }
}

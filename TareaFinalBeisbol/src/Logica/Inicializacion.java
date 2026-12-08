package Logica;

import java.util.ArrayList;

public class Inicializacion {

   
    public static ArrayList<Estadio> crearEstadios() {
        ArrayList<Estadio> estadios = new ArrayList<Estadio>();
        estadios.add(new Estadio("Latinoamericano", 55000, "La Habana"));
        estadios.add(new Estadio("Victoria de Giron", 27000, "Matanzas"));
        estadios.add(new Estadio("Augusto Cesar Sandino", 18000, "Villa Clara"));
        estadios.add(new Estadio("Guillermon Moncada", 25000, "Santiago de Cuba"));
        return estadios;
    }

    
    //  Equipos (cada uno con sus 10 integrantes)
  
    public static ArrayList<Equipo> crearEquipos() {
        ArrayList<Equipo> equipos = new ArrayList<Equipo>();
        equipos.add(equipoPinarDelRio());
        equipos.add(equipoArtemisa());
        equipos.add(equipoLaHabana());
        equipos.add(equipoMayabeque());
        equipos.add(equipoMatanzas());
        equipos.add(equipoCienfuegos());
        equipos.add(equipoVillaClara());
        equipos.add(equipoSanctiSpiritus());
        equipos.add(equipoCiegoDeAvila());
        equipos.add(equipoCamaguey());
        equipos.add(equipoLasTunas());
        equipos.add(equipoHolguin());
        equipos.add(equipoGranma());
        equipos.add(equipoSantiagoDeCuba());
        equipos.add(equipoGuantanamo());
        equipos.add(equipoIslaDeLaJuventud());
        return equipos;
    }

    private static Equipo equipoPinarDelRio() {
        Equipo e = new Equipo("PRI", "Vegueros", "Pinar del Rio", 63, 4, "Tabaco", "Verde", "Ramon Lazo Portuondo");
        e.addIntegrante(new Entrenador("80101500130", "Yoandy Soto Fernandez", 33, 11, 31));
        e.addIntegrante(new Entrenador("68080100287", "Elier Leyva Lazo", 42, 3, 15));
        e.addIntegrante(new Entrenador("73061200348", "Misael Portuondo Lara", 56, 5, 20));
        e.addIntegrante(new Entrenador("67091800437", "Raul Naranjo Sanchez", 7, 3, 16));
        e.addIntegrante(new Entrenador("65121200546", "Maikel Acosta Fernandez", 15, 12, 24));
        e.addIntegrante(new Bateador("02101600650", "Hector Rojas Montero", 39, 9, "Jardinero central", 505, 164, 15));
        e.addIntegrante(new Bateador("98011900728", "Felix Diaz Mesa", 40, 9, "Campo corto", 538, 178, 17));
        e.addIntegrante(new Bateador("91122000854", "Yordanis Sanchez Varona", 36, 11, "Jardinero derecho", 275, 92, 18));
        e.addIntegrante(new Lanzador("00082300969", "Osvaldo Ortiz Reyes", 27, 8, "Lanzador", 34, 5, 0, 160, 69, 3.49f));
        e.addIntegrante(new Lanzador("02071401025", "Raul Rubio Aguilar", 51, 8, "Lanzador", 39, 5, 2, 144, 69, 3.88f));
        return e;
    }

    private static Equipo equipoArtemisa() {
        Equipo e = new Equipo("ART", "Cazadores", "Artemisa", 14, 1, "Venado", "Verde claro", "Yoandy Gonzalez Sanchez");
        e.addIntegrante(new Entrenador("79092501163", "Idalberto Ortiz Vazquez", 42, 13, 31));
        e.addIntegrante(new Entrenador("75082601212", "Dairon Rivero Pino", 57, 2, 14));
        e.addIntegrante(new Entrenador("73080601354", "Danny Varona Garcia", 39, 14, 33));
        e.addIntegrante(new Entrenador("80060401424", "Misael Montero Sanchez", 30, 12, 23));
        e.addIntegrante(new Entrenador("67011501574", "Armando Rubio Fernandez", 52, 9, 12));
        e.addIntegrante(new Bateador("02111201619", "Yoandy Lazo Vazquez", 34, 11, "Tercera base", 272, 85, 10));
        e.addIntegrante(new Bateador("01031801728", "Yordanis Dominguez Diaz", 32, 12, "Primera base", 548, 160, 17));
        e.addIntegrante(new Bateador("91072201820", "Yaniel Baez Portuondo", 24, 5, "Receptor", 556, 181, 18));
        e.addIntegrante(new Lanzador("96010401949", "Alexei Rodriguez Rubio", 13, 4, "Lanzador", 46, 6, 0, 146, 76, 4.22f));
        e.addIntegrante(new Lanzador("95111002057", "Frank Lopez Zayas", 17, 8, "Lanzador", 42, 6, 0, 83, 57, 5.56f));
        return e;
    }

    private static Equipo equipoLaHabana() {
        Equipo e = new Equipo("LHA", "Industriales", "La Habana", 63, 12, "Leon", "Azul", "Maikel Mendoza Soto");
        e.addIntegrante(new Entrenador("67091302104", "Eduardo Pena Cruz", 52, 11, 21));
        e.addIntegrante(new Entrenador("66082802296", "Rafael Torres Varona", 11, 2, 22));
        e.addIntegrante(new Entrenador("69111702327", "Hector Diaz Ramirez", 10, 13, 16));
        e.addIntegrante(new Entrenador("77051402468", "Rolando Fernandez Quesada", 38, 12, 20));
        e.addIntegrante(new Entrenador("76030902559", "Elier Cespedes Mesa", 34, 6, 14));
        e.addIntegrante(new Bateador("91092602667", "Leonardo Mesa Martinez", 14, 8, "Jardinero central", 340, 90, 17));
        e.addIntegrante(new Bateador("00061402769", "Vladimir Cruz Hernandez", 28, 8, "Segunda base", 359, 91, 4));
        e.addIntegrante(new Bateador("00102602868", "Reynaldo Lopez Soto", 40, 9, "Tercera base", 430, 138, 13));
        e.addIntegrante(new Lanzador("94100902985", "Rigoberto Diaz Martinez", 22, 10, "Lanzador", 37, 5, 2, 173, 38, 1.78f));
        e.addIntegrante(new Lanzador("90062403023", "Rafael Lara Martinez", 30, 11, "Lanzador", 36, 3, 1, 101, 31, 2.49f));
        return e;
    }

    private static Equipo equipoMayabeque() {
        Equipo e = new Equipo("MAY", "Huracanes", "Mayabeque", 14, 0, "Huracan", "Rojo", "Julio Lazo Aguilar");
        e.addIntegrante(new Entrenador("78010203112", "Alberto Hernandez Baez", 38, 8, 19));
        e.addIntegrante(new Entrenador("82102803244", "Frank Cespedes Naranjo", 54, 3, 9));
        e.addIntegrante(new Entrenador("77062003327", "Humberto Naranjo Acosta", 5, 11, 15));
        e.addIntegrante(new Entrenador("76092203432", "Pavel Pedroso Mesa", 19, 12, 18));
        e.addIntegrante(new Entrenador("78011003588", "Eliecer Pedroso Marrero", 21, 7, 11));
        e.addIntegrante(new Bateador("95041803607", "Danny Lopez Ramirez", 11, 9, "Primera base", 413, 121, 2));
        e.addIntegrante(new Bateador("95102103783", "Michel Hernandez Acosta", 17, 9, "Segunda base", 312, 75, 6));
        e.addIntegrante(new Bateador("96042503853", "Vladimir Castillo Cespedes", 59, 7, "Tercera base", 546, 133, 15));
        e.addIntegrante(new Lanzador("00091303932", "Reinier Castillo Hernandez", 58, 9, "Lanzador", 28, 3, 0, 164, 70, 3.46f));
        e.addIntegrante(new Lanzador("92111904011", "Yadier Ortiz Gonzalez", 1, 6, "Lanzador", 21, 2, 1, 133, 41, 2.5f));
        return e;
    }

    private static Equipo equipoMatanzas() {
        Equipo e = new Equipo("MTZ", "Cocodrilos", "Matanzas", 63, 3, "Cocodrilo", "Amarillo", "Rafael Mesa Portuondo");
        e.addIntegrante(new Entrenador("85041604107", "Jorge Leyva Portuondo", 53, 15, 18));
        e.addIntegrante(new Entrenador("77121204229", "Rigoberto Rubio Aguilar", 17, 15, 22));
        e.addIntegrante(new Entrenador("76061504381", "Maikel Ortiz Gil", 22, 7, 16));
        e.addIntegrante(new Entrenador("71032104452", "Reinier Zayas Perez", 41, 9, 21));
        e.addIntegrante(new Entrenador("78012104522", "Ariel Baez Barrios", 34, 7, 26));
        e.addIntegrante(new Bateador("93121904639", "Osmany Gonzalez Reyes", 49, 9, "Campo corto", 301, 102, 2));
        e.addIntegrante(new Bateador("00031704713", "Ariel Sanchez Marrero", 48, 11, "Primera base", 444, 128, 18));
        e.addIntegrante(new Bateador("90121904884", "Eduardo Ramirez Pedroso", 21, 5, "Jardinero izquierdo", 449, 119, 10));
        e.addIntegrante(new Lanzador("01110104977", "Rafael Varona Acosta", 4, 4, "Lanzador", 38, 5, 1, 97, 49, 4.09f));
        e.addIntegrante(new Lanzador("90031105069", "Reinier Ramirez Hernandez", 43, 9, "Lanzador", 42, 6, 2, 101, 71, 5.69f));
        return e;
    }

    private static Equipo equipoCienfuegos() {
        Equipo e = new Equipo("CFG", "Elefantes", "Cienfuegos", 63, 1, "Elefante", "Gris", "Ramon Portuondo Vazquez");
        e.addIntegrante(new Entrenador("69102005131", "Orlando Martinez Lazo", 57, 5, 25));
        e.addIntegrante(new Entrenador("67070905278", "Michel Pena Lopez", 46, 9, 15));
        e.addIntegrante(new Entrenador("80021805366", "Alberto Rubio Batista", 42, 7, 25));
        e.addIntegrante(new Entrenador("83060305408", "Felix Fernandez Gil", 50, 12, 29));
        e.addIntegrante(new Entrenador("73110805521", "Frank Acosta Portuondo", 1, 9, 21));
        e.addIntegrante(new Bateador("02080805688", "Yasiel Salazar Escobar", 54, 4, "Jardinero izquierdo", 502, 137, 7));
        e.addIntegrante(new Bateador("93031505795", "Osmany Vazquez Bermudez", 24, 7, "Segunda base", 429, 118, 20));
        e.addIntegrante(new Bateador("95052705856", "Osvaldo Sanchez Morales", 5, 2, "Jardinero derecho", 315, 87, 12));
        e.addIntegrante(new Lanzador("94051905958", "Yosvany Ortiz Pino", 55, 2, "Lanzador", 60, 7, 1, 98, 60, 4.96f));
        e.addIntegrante(new Lanzador("00112706085", "Jesus Morales Cabrera", 20, 8, "Lanzador", 41, 6, 1, 92, 68, 5.99f));
        return e;
    }

    private static Equipo equipoVillaClara() {
        Equipo e = new Equipo("VCL", "Naranjas", "Villa Clara", 63, 5, "Naranja", "Naranja", "Reynaldo Acosta Batista");
        e.addIntegrante(new Entrenador("75102106178", "Rolando Rubio Cespedes", 42, 6, 13));
        e.addIntegrante(new Entrenador("80060106204", "Jesus Castillo Lara", 22, 14, 32));
        e.addIntegrante(new Entrenador("75012506326", "Maikel Portuondo Aguilar", 4, 3, 14));
        e.addIntegrante(new Entrenador("67092306424", "Armando Cespedes Perez", 26, 11, 25));
        e.addIntegrante(new Entrenador("75041506526", "Humberto Leyva Ramirez", 47, 3, 10));
        e.addIntegrante(new Bateador("98030406603", "Leonardo Montero Gonzalez", 12, 10, "Campo corto", 463, 142, 23));
        e.addIntegrante(new Bateador("97112206743", "Eliecer Batista Lazo", 1, 4, "Receptor", 344, 99, 18));
        e.addIntegrante(new Bateador("03050206882", "Elier Diaz Hernandez", 18, 6, "Jardinero derecho", 560, 158, 17));
        e.addIntegrante(new Lanzador("95051706993", "Carlos Baez Alvarez", 36, 4, "Lanzador", 50, 8, 1, 176, 54, 2.49f));
        e.addIntegrante(new Lanzador("00111707087", "Armando Cespedes Baez", 45, 12, "Lanzador", 57, 5, 1, 88, 71, 6.54f));
        return e;
    }

    private static Equipo equipoSanctiSpiritus() {
        Equipo e = new Equipo("SSP", "Gallos", "Sancti Spiritus", 63, 2, "Gallo", "Rojo oscuro", "Yordanis Soto Fernandez");
        e.addIntegrante(new Entrenador("82032507132", "Hector Cabrera Quesada", 55, 4, 9));
        e.addIntegrante(new Entrenador("84040107259", "Alberto Alvarez Acosta", 33, 12, 18));
        e.addIntegrante(new Entrenador("69090707334", "Felix Pino Zayas", 34, 10, 29));
        e.addIntegrante(new Entrenador("75062107450", "Armando Soto Marrero", 39, 4, 24));
        e.addIntegrante(new Entrenador("69101807590", "Reinier Marrero Sanchez", 21, 10, 19));
        e.addIntegrante(new Bateador("94052707622", "Orlando Aguilar Morales", 32, 1, "Segunda base", 543, 128, 23));
        e.addIntegrante(new Bateador("01012507723", "Yoelvis Sanchez Montero", 56, 3, "Jardinero central", 432, 105, 7));
        e.addIntegrante(new Bateador("93091207869", "Ariel Naranjo Leyva", 43, 5, "Jardinero izquierdo", 500, 165, 2));
        e.addIntegrante(new Lanzador("90080107907", "Lazaro Batista Dominguez", 22, 9, "Lanzador", 46, 5, 1, 98, 70, 5.79f));
        e.addIntegrante(new Lanzador("03021408084", "Idalberto Torres Rubio", 24, 4, "Lanzador", 36, 4, 0, 100, 57, 4.62f));
        return e;
    }

    private static Equipo equipoCiegoDeAvila() {
        Equipo e = new Equipo("CAV", "Tigres", "Ciego de Avila", 58, 2, "Tigre", "Amarillo", "Dayron Valdes Castillo");
        e.addIntegrante(new Entrenador("71052108194", "Dairon Ortiz Guerra", 43, 15, 29));
        e.addIntegrante(new Entrenador("71120708214", "Jesus Fernandez Batista", 32, 9, 14));
        e.addIntegrante(new Entrenador("68030708382", "Idalberto Torres Acosta", 14, 13, 21));
        e.addIntegrante(new Entrenador("69112108434", "Raul Bermudez Barrios", 24, 2, 22));
        e.addIntegrante(new Entrenador("80091508534", "Yasiel Zayas Diaz", 11, 8, 11));
        e.addIntegrante(new Bateador("96102108675", "Roberto Rivero Vazquez", 35, 8, "Primera base", 536, 136, 13));
        e.addIntegrante(new Bateador("91081508744", "Armando Mesa Escobar", 28, 11, "Jardinero central", 536, 142, 10));
        e.addIntegrante(new Bateador("94010308875", "Yunier Garcia Cabrera", 47, 5, "Jardinero derecho", 519, 166, 5));
        e.addIntegrante(new Lanzador("97101608969", "Yosvany Sanchez Lazo", 54, 10, "Lanzador", 48, 6, 1, 162, 76, 3.8f));
        e.addIntegrante(new Lanzador("03050109005", "Misael Garcia Salazar", 30, 9, "Lanzador", 28, 2, 1, 91, 35, 3.12f));
        return e;
    }

    private static Equipo equipoCamaguey() {
        Equipo e = new Equipo("CMG", "Toros", "Camaguey", 63, 1, "Toro", "Negro", "Humberto Cabrera Lopez");
        e.addIntegrante(new Entrenador("72070809165", "Frank Montero Gonzalez", 47, 13, 30));
        e.addIntegrante(new Entrenador("84031509224", "Felix Lopez Dominguez", 55, 9, 19));
        e.addIntegrante(new Entrenador("80090109363", "Reynaldo Quesada Marrero", 58, 9, 24));
        e.addIntegrante(new Entrenador("79031009430", "Hector Lazo Aguilar", 22, 2, 21));
        e.addIntegrante(new Entrenador("83011209577", "Hector Ramirez Cabrera", 46, 14, 30));
        e.addIntegrante(new Bateador("97072609614", "Lazaro Gil Montero", 10, 3, "Primera base", 361, 106, 19));
        e.addIntegrante(new Bateador("90052509721", "Hector Aguilar Barrios", 20, 4, "Campo corto", 455, 153, 9));
        e.addIntegrante(new Bateador("01112609891", "Rigoberto Lopez Ibarra", 31, 4, "Segunda base", 293, 75, 3));
        e.addIntegrante(new Lanzador("00012809924", "Rafael Pena Varona", 16, 9, "Lanzador", 55, 8, 1, 168, 54, 2.6f));
        e.addIntegrante(new Lanzador("93011010079", "Rafael Gonzalez Varona", 21, 5, "Lanzador", 23, 2, 0, 163, 29, 1.44f));
        return e;
    }

    private static Equipo equipoLasTunas() {
        Equipo e = new Equipo("LTU", "Lenadores", "Las Tunas", 50, 1, "Lenador", "Verde", "Osvaldo Garcia Rivero");
        e.addIntegrante(new Entrenador("82060810168", "Carlos Naranjo Fernandez", 47, 15, 19));
        e.addIntegrante(new Entrenador("65071310271", "Ariel Ibarra Leyva", 35, 5, 9));
        e.addIntegrante(new Entrenador("70040610371", "Eduardo Portuondo Salazar", 11, 11, 19));
        e.addIntegrante(new Entrenador("73112110421", "Maikel Fernandez Hernandez", 36, 7, 22));
        e.addIntegrante(new Entrenador("69102810566", "Felix Valdes Mesa", 41, 7, 12));
        e.addIntegrante(new Bateador("97090410617", "Yoandy Mesa Quesada", 34, 3, "Jardinero derecho", 326, 99, 12));
        e.addIntegrante(new Bateador("96111910743", "Julio Batista Fernandez", 38, 11, "Jardinero central", 295, 99, 17));
        e.addIntegrante(new Bateador("91070810838", "Humberto Leyva Mendoza", 59, 4, "Jardinero izquierdo", 552, 128, 10));
        e.addIntegrante(new Lanzador("95120610991", "Maikel Dominguez Martinez", 16, 1, "Lanzador", 56, 6, 2, 148, 25, 1.37f));
        e.addIntegrante(new Lanzador("97020311016", "Yoandy Soto Cabrera", 32, 11, "Lanzador", 35, 5, 0, 157, 57, 2.94f));
        return e;
    }

    private static Equipo equipoHolguin() {
        Equipo e = new Equipo("HOL", "Cachorros", "Holguin", 63, 1, "Cachorro", "Blanco", "Michel Sanchez Montero");
        e.addIntegrante(new Entrenador("68042711141", "Dairon Gil Garcia", 17, 9, 15));
        e.addIntegrante(new Entrenador("73082511256", "Danny Rubio Baez", 2, 15, 30));
        e.addIntegrante(new Entrenador("84071611337", "Frank Mesa Ramirez", 29, 6, 23));
        e.addIntegrante(new Entrenador("65040711489", "Raul Pino Salazar", 39, 3, 23));
        e.addIntegrante(new Entrenador("75032611512", "Jorge Quesada Diaz", 19, 8, 18));
        e.addIntegrante(new Bateador("98091311688", "Osvaldo Batista Ibarra", 10, 5, "Jardinero izquierdo", 452, 114, 19));
        e.addIntegrante(new Bateador("01102711725", "Michel Ramirez Acosta", 25, 1, "Jardinero derecho", 374, 93, 11));
        e.addIntegrante(new Bateador("97110211878", "Michel Bermudez Gonzalez", 41, 11, "Campo corto", 547, 133, 14));
        e.addIntegrante(new Lanzador("93122111968", "Julio Pedroso Gil", 53, 7, "Lanzador", 58, 8, 2, 118, 78, 5.35f));
        e.addIntegrante(new Lanzador("93011412067", "Idalberto Quesada Soto", 1, 9, "Lanzador", 59, 8, 1, 176, 49, 2.26f));
        return e;
    }

    private static Equipo equipoGranma() {
        Equipo e = new Equipo("GRA", "Alazanes", "Granma", 50, 2, "Alazan", "Rojo", "Alfredo Gil Valdes");
        e.addIntegrante(new Entrenador("84071612120", "Idalberto Portuondo Torres", 36, 4, 22));
        e.addIntegrante(new Entrenador("82020412214", "Reynaldo Reyes Lopez", 38, 7, 10));
        e.addIntegrante(new Entrenador("85092112312", "Rolando Valdes Lazo", 25, 9, 23));
        e.addIntegrante(new Entrenador("68022512443", "Vladimir Sanchez Naranjo", 23, 6, 9));
        e.addIntegrante(new Entrenador("68110412524", "Rigoberto Zayas Ferrer", 56, 12, 28));
        e.addIntegrante(new Bateador("03021812654", "Jesus Diaz Fernandez", 48, 8, "Segunda base", 427, 109, 16));
        e.addIntegrante(new Bateador("97080212757", "Yordanis Batista Bermudez", 2, 2, "Receptor", 260, 79, 15));
        e.addIntegrante(new Bateador("96110312832", "Odalys Morales Cabrera", 7, 3, "Jardinero central", 300, 101, 15));
        e.addIntegrante(new Lanzador("99102612939", "Osvaldo Cespedes Gil", 16, 3, "Lanzador", 35, 4, 1, 101, 25, 2.0f));
        e.addIntegrante(new Lanzador("96110313073", "Felix Soto Rojas", 14, 2, "Lanzador", 47, 7, 2, 108, 48, 3.6f));
        return e;
    }

    private static Equipo equipoSantiagoDeCuba() {
        Equipo e = new Equipo("SCU", "Avispas", "Santiago de Cuba", 63, 4, "Avispa", "Amarillo", "Frank Acosta Soto");
        e.addIntegrante(new Entrenador("66092013132", "Hector Naranjo Pedroso", 56, 8, 19));
        e.addIntegrante(new Entrenador("71122513293", "Yaniel Ibarra Ramirez", 38, 8, 19));
        e.addIntegrante(new Entrenador("74051013314", "Humberto Valdes Perez", 20, 7, 26));
        e.addIntegrante(new Entrenador("75122113415", "Vladimir Ferrer Reyes", 15, 5, 18));
        e.addIntegrante(new Entrenador("84082013548", "Yoelvis Martinez Barrios", 48, 12, 28));
        e.addIntegrante(new Bateador("95012513645", "Pavel Bermudez Batista", 53, 7, "Jardinero central", 481, 141, 20));
        e.addIntegrante(new Bateador("96080213777", "Yosvany Pino Pedroso", 39, 6, "Jardinero derecho", 378, 119, 2));
        e.addIntegrante(new Bateador("02061413833", "Pavel Baez Pino", 34, 2, "Jardinero izquierdo", 526, 177, 3));
        e.addIntegrante(new Lanzador("92012313946", "Ernesto Morales Naranjo", 12, 4, "Lanzador", 36, 3, 0, 87, 29, 2.7f));
        e.addIntegrante(new Lanzador("90050514013", "Rolando Castillo Lopez", 55, 10, "Lanzador", 26, 4, 2, 146, 65, 3.61f));
        return e;
    }

    private static Equipo equipoGuantanamo() {
        Equipo e = new Equipo("GTM", "Indios", "Guantanamo", 58, 0, "Indio", "Rojo", "Lisandro Garcia Martinez");
        e.addIntegrante(new Entrenador("65051414147", "Rigoberto Leyva Rubio", 51, 9, 29));
        e.addIntegrante(new Entrenador("71011414239", "Reinier Aguilar Lara", 60, 14, 31));
        e.addIntegrante(new Entrenador("84072314306", "Alexei Naranjo Mendoza", 5, 10, 18));
        e.addIntegrante(new Entrenador("79112114418", "Yoandy Pedroso Cespedes", 38, 8, 26));
        e.addIntegrante(new Entrenador("69070714534", "Misael Naranjo Cabrera", 56, 14, 20));
        e.addIntegrante(new Bateador("90020714659", "Pavel Garcia Barrios", 48, 5, "Segunda base", 331, 103, 24));
        e.addIntegrante(new Bateador("99110314735", "Rigoberto Castillo Torres", 47, 6, "Primera base", 450, 151, 2));
        e.addIntegrante(new Bateador("98022714869", "Alexei Rivero Castillo", 25, 9, "Jardinero derecho", 424, 109, 11));
        e.addIntegrante(new Lanzador("98052214915", "Pavel Rojas Dominguez", 3, 4, "Lanzador", 49, 7, 0, 101, 34, 2.73f));
        e.addIntegrante(new Lanzador("97022115076", "Orlando Soto Pedroso", 9, 6, "Lanzador", 50, 6, 0, 177, 36, 1.65f));
        return e;
    }

    private static Equipo equipoIslaDeLaJuventud() {
        Equipo e = new Equipo("IJV", "Piratas", "Isla de la Juventud", 40, 0, "Pirata", "Negro", "Armando Rodriguez Ortiz");
        e.addIntegrante(new Entrenador("77120415126", "Michel Lopez Rojas", 23, 6, 23));
        e.addIntegrante(new Entrenador("67081115236", "Michel Diaz Rivero", 55, 12, 28));
        e.addIntegrante(new Entrenador("67052515355", "Ariel Torres Pena", 15, 15, 19));
        e.addIntegrante(new Entrenador("65011115425", "Yosvany Lara Rubio", 47, 5, 25));
        e.addIntegrante(new Entrenador("73081715552", "Yoelvis Ferrer Morales", 18, 7, 13));
        e.addIntegrante(new Bateador("01070215680", "Rafael Ferrer Barrios", 31, 8, "Tercera base", 544, 168, 23));
        e.addIntegrante(new Bateador("00091215751", "Armando Salazar Fernandez", 41, 9, "Receptor", 353, 102, 10));
        e.addIntegrante(new Bateador("00100215860", "Reinier Vazquez Varona", 3, 1, "Segunda base", 260, 72, 23));
        e.addIntegrante(new Lanzador("91041415928", "Rafael Alvarez Aguilar", 20, 5, "Lanzador", 45, 4, 2, 125, 32, 2.07f));
        e.addIntegrante(new Lanzador("01091616044", "Yadier Reyes Gil", 10, 1, "Lanzador", 33, 4, 2, 81, 32, 3.2f));
        return e;
    }

}
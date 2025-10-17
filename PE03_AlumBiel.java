package Entregues.PE03;

import java.util.Scanner;

class PE03_AlumBiel {

    public static void main(String[] args) {
        // Creació de l'escàner
        Scanner esc = new Scanner(System.in);

        // Definir variables i per defecte les posem a 0 o nules 
        String menu,name="",modify,imcCategory="",weightString,heightString;
        int age=0,fcMax=0;
        double weight=0,height=0,imc=0,water=0;

        // Aquest és el bucle principal que inclou tot el programa. 
        // Gràcies a aquest bucle, cada cop que sortim d'una de les opcions ens torna a aparèixer el menú principal
        while (true){
        System.out.println("Escriu una de les següents lletres per seleccionar l'opció:");
        System.out.println("a) Introduir dades");
        System.out.println("b) Modificar dades");
        System.out.println("c) Visualitzar dades");
        System.out.println("d) Sortir");
        menu = esc.next();

        // Aquí creo un switch per cada una deles 4 opcions principals, i s'identifiquen amb la seva lletra correponent (a,b,c,d)
        switch (menu) {
            case "a": // Aquesta és la primera opció (introduir dades)
            esc.nextLine(); // Amb el nextLine netejo la línia pendent en l'entrada anterior, ja que em donava errors

            //A partir d'aquí he creat un bucle per cada dada que demana el programa, així, si introduïm una dada que no toca ens torna a fer la pregunta fins que responem bé
            while (true) {
                System.out.println("Introdueix el teu nom complet:");
                name = esc.nextLine();
                if (name.isEmpty()) {  //Si el nom està buit (no introduïm res) surt el missatge de sota
                    System.out.println("Error: El nom no pot quedar buit.");
                }

                else{
                    break; //Si introduïm les dades correctament, surt del bucle i continua amb la següent pregunta
                }                
            }

               
            while (true) { // Segon bucle per introduir la edat
                System.out.println("Introdueix la teva edat:");
                
                try {
                    age = Integer.parseInt(esc.nextLine());

                    if (age > 120 || age <=0) {  // Si l'edat introduïda és més gran que 120, 0 o menys que 0 surt el missatge d'error de sota i ens torna a preguntar
                        System.out.println("Error: L'edat ha de ser un enter positiu <= 120.");
                        
                    }

                    else {
                        break;  //Si introduïm les dades correctament, surt del bucle i continua amb la següent pregunta
                    }
                } catch (NumberFormatException e) {  // En aquest cas, com he inclòs un try, l'he de tancar amb un catch, on he inclòs un missatge d'error pels altres casos
                    System.out.println("Error: Format númeric invàlid"); 
                }

            }               
            

            while (true) { // Tercer bucle per introduir el pes
                System.out.println("Introdueix el teu pes en kg (es pot incloure un decimal):");
                      
                try {
                    // Primer el pes és un String, perquè accepti . i , sense problemes
                    weightString = esc.next();       
                    weightString = weightString.replace(',','.'); // Reemplaço la "," per "." perquè alhora d'introduir decimals siguin vàlides les dues opcions
                    weight = Double.parseDouble(weightString);
                    // I ara converteixo a double per poder fer els càlculs més endavant

                    
                    if (weight > 400 || weight <= 0) {  // Si el pes es superior a 400, 0 o inferior a 0, mostra el missatge de sota
                        System.out.println("Error: El pes ha de ser un decimal positiu raonable.");
                    }
                    else{
                        break; //Si introduïm les dades correctament, surt del bucle i continua amb la següent pregunta
                    }


                } catch (Exception e) {  // Aquí he inclòs un missatge d'error pels altres casos
                    System.out.println("Error: Format númeric invàlid");
                }   
            }

            while (true) { // Quart bucle per introduir l'alçada
                System.out.println("Introdueix la teva alçada en metres:");
                
                try {
                    // Aquí és igual al pes, al principi és String perquè accepti . i ,
                    heightString = esc.next();
                    heightString = heightString.replace(',','.'); // Reemplaço la "," per "." perquè alhora d'introduir decimals siguin vàlides les dues opcions
                    height = Double.parseDouble(heightString);
                    // I ara converteixo a double per poder fer els càlculs més endavant

                    if (height < 0.5 || height > 2.5 ) {  //Si l'alçada és inferior a 0.5 o superior a 2.5 mostra el missatge de sota
                        System.out.println("Error: L'alçada ha de ser un decimal positiu entre 0.5 i 2.5 metres.");
                    }
                    else{
                        break;  //Si introduïm les dades correctament, surt del bucle i continua amb la següent pregunta
                    }
                } catch (Exception e) {  // Aquí he inclòs un missatge d'error pels altres casos
                    System.out.println("Error: Format númeric invàlid");

                }
            }
                
                System.out.println();
                System.out.println("Dades enregistrades!"); //Un cop introduïdes totes les dades mostra aquest missatge
                System.out.println();

            break;  // Amb aquest break tanquem el case a i tornem al menú principal

            

            case "b": // Aquesta és la segona opció (modificar dades)

            // Si els valors principals són igual a 0 o nul vol dir que no em introduit cap dada encara, per tant ens apareix un missatge i ens torna al menú principal
            if (name.equals("") && age == 0 && weight == 0 && height == 0) {
                
                System.out.println();
                System.out.println("No s'ha introduit cap dada, si us plau, introdueixi les dades abans de modificar.");
                System.out.println();
                break;

            }            
            // Si no es compleix l'if és perque ja em introduit les dades i ara volem modificar alguna:
                System.out.println();
                System.out.println("Escull la dada que vols modificar escrivint la seva lletra:");
                System.out.println("a) Nom");
                System.out.println("b) Edat");
                System.out.println("c) Pes");
                System.out.println("d) Alçada");
                modify = esc.next();

                switch (modify) {  // Obro un altre switch dins del case "b" per seleccionar entre 4 opcions quina volem modificar
                    case "a":
                        esc.nextLine(); 
                        System.out.println("Nou nom complet: ");
                        name = esc.nextLine();
                    
                        break;
                

                    case "b":
                        esc.nextLine();
                        System.out.println("Nova edat: ");
                        age = esc.nextInt();
                
                        break;


                    case "c":
                        System.out.println("Nou pes (kg): ");
                        weightString = esc.next();

                        weightString = weightString.replace(',','.');
                        weight = Double.parseDouble(weightString);

                        break;


                    case "d":
                        System.out.println("Nova alçada (m): ");
                        heightString = esc.next();

                        heightString = heightString.replace(',','.');
                        height = Double.parseDouble(heightString);

                        break;

                   
                }
                // Un cop modificada la dada, apareix aquest missatge i ens torna al menú principal
                        System.out.println();
                        System.out.println("Canvi enregistrat!");
                        System.out.println();
                        break;



            case "c":  // Aquesta és la tercera opció (visualitzar dades)

            // Aquí faig el mateix que en modificar dades en cas de no haber introduit res
            if (name.equals("") && age == 0 && weight == 0 && height == 0) {
                
                System.out.println();
                System.out.println("No s'ha introduit cap dada, si us plau, introdueixi les dades abans de visualitzar.");
                System.out.println();
                break;

            }

            //Aquest és el càlcul per l'imc
            imc = weight / Math.pow(height,2); // Amb Math.pow elevo la variable al número indicat
            fcMax = 220-age;  // Aquest és el càlcul de la freqüència màxima

            // Aquí hi ha una sèria d'if, else if i else per depenent del resultat del calcul que em fet abans de l'imc, mostri un missatge o un altre
            if (imc<18.5){
                imcCategory = "pes baix";
            }
            else if (imc>18.5 && imc <24.9) {
                imcCategory = "pes normal";
            }
           else if (imc>25 && imc <29.9) {
                imcCategory = "sobrepès";
            }
           else { // Si el número no és cap d'aquests, obesitat
                imcCategory = "obesitat";
            }            

                    // Un cop fets els càlculs, aquest és l'informe de salut segons les dades introduïdes:
                    System.out.println();
                    System.out.println("Hola, " + name + " !");
                    System.out.println("Edat: " + age + " anys " + "| Pes: " + weight + " kg " + "| Alçada: " + height + " m ");
                    
                    System.out.printf("IMC: %.2f (%s)\n",imc , imcCategory ); //Aquí com que hi ha dos valors (el imc i el imcCategory) el %.2f pertany a imc i el (%s) pertany al imcCategory (van per ordre). Així, aconsegueixo mostrar solament 2 decimals
                    System.out.println("Freqüència màxima estimada: " + fcMax + " bpm");
                    System.out.println("Zona de freqüència cardíaca recomanable: entre " + Math.round(fcMax/2) + " i " + Math.round(0.85 * fcMax) + " bpm"); //Amb Math.round arrodoneixo els valors a enters
                    water=weight * 0.035;                                                   //Calculo el 50% de la freqüència màxima i el 85%
                    //L'aigua recomanada és el pes * 35ml per kg, que pasaat a l són 0.035                                                 
                    System.out.printf("Aigua recomanada: %.2f L/dia\n",water); // Faig el mateix que al imc per mostrar 2 decimals
                    System.out.println("Any de naixement aproximat: " + (2025-age)); // Resto l'any actual i l'edad introduïda

                    System.out.println();
                    break; // Surt d'aquesta opció i torna al menú principal per seguir fent informes d'altres usuaris


        case "d":  // Aquesta és la quarta i última opció (sortir)
                   // Simplement, mostra un missatge de sortida, tanca l'escàner i el programa
            System.out.println("Sortint del programa...");
            esc.close();
            return;
        }
    }
    }
}
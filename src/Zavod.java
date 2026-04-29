import java.util.Random;
import java.util.Scanner;
public class Zavod {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int pozice = 6;
        int palivo = 100;
        int poskozeni = 0;

        // 0uvod
        System.out.println("");
        System.out.println("instrukce:");
        System.out.println("Tento projekt je hra o zavodu, budete delat rozhodnuti ktera budou mit dopad na hru a ve hre se budou vyskytovat");
        System.out.println("nahodne události ktere take budou mit dopad na vas vysledek.");
        System.out.println("Aby jste si mohli vybrat moznost, napiste cislo dane moznosti do terminalu.");
        System.out.println("");
        System.out.println("");
        System.out.println("Nasedáš do svého auta, potvrzuješ se svým týmem, že vše je tak, jak má být");
        System.out.println("");

        System.out.println("Vsichni netrpelive cekaji na start zavodu.");
        System.out.println("Rozsvítí se červená světla.");
        System.out.println("3... 2... 1...");
        System.out.println("START");
        System.out.println("");

        // 1situace
        System.out.println("Zacatek závodu.");

        while (true) {
            System.out.println("Chces odstartovat:");
            System.out.println("1 - agresivně");
            System.out.println("2 - opatrně");
            System.out.print("Zadejte číslo možnosti: ");

            if (scanner.hasNextInt()) {

                int input = scanner.nextInt();

                if (input != 1 && input != 2) {
                    System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu.");
                    continue;
                }

                if (input == 1) {

                    pozice = pozice-2;
                    palivo = palivo-10;
                    poskozeni = poskozeni+10;

                    System.out.println("Vyrazil jsi velmi rychle, predjel si.");
                    break;

                } else {

                    palivo = palivo-5;
                    System.out.println("Rozjel ses opatrně.");
                    break;
                }

            } else {
                System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu.");
                scanner.next();
            }
        }

        if (pozice < 1) pozice = 1;
        if (pozice > 10) pozice = 10;

        vypisStav(pozice, palivo, poskozeni, random);

        //2situace

        System.out.println("\nPřed tebou se vytvořila skupina aut.");

        while (true) {

            if (pozice == 1) {

                System.out.println("Jsi první.");
                System.out.println("1 - Bránit pozici");
                System.out.println("2 -Šetřit auto");

            } else {

                System.out.println("1) Pokusit se předjet");
                System.out.println("2) Počkat");
            }

            System.out.print("Zadejte číslo možnosti: ");

            if (scanner.hasNextInt()) {

                int input = scanner.nextInt();

                if (input != 1 && input != 2) {
                    System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu.");
                    continue;
                }

                if (input == 1) {

                    if (pozice == 1) {

                        palivo =palivo-10;
                        poskozeni =poskozeni+5;

                        System.out.println("Bráníš první místo.");

                    } else {

                        if (random.nextInt(100) < 50) {

                            System.out.println("Předjetí vyšlo.");
                            pozice = pozice-1;

                        } else {

                            System.out.println("Soupeř tě zavřel.");
                            pozice = pozice+1;
                            poskozeni =poskozeni+8;
                        }

                        palivo =palivo-8;
                    }

                    break;

                } else {

                    System.out.println("Zůstáváš za soupeřem.");
                    palivo =palivo-4;
                    break;
                }

            } else {
                System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu.");
                scanner.next();
            }
        }

        if (pozice < 1) pozice = 1;
        if (pozice > 10) pozice = 10;

        vypisStav(pozice, palivo, poskozeni, random);

        //2.5situace

        if (random.nextInt(100) < 50) {
            while  (true) {
                System.out.println("Zacalo prset:");
                System.out.println("1 - Chces zajet do boxu pro jine pneumatiky?");
                System.out.println("2 - Chces jet dal?");
                System.out.print("Zadejte číslo možnosti: ");

                if (scanner.hasNextInt()) {

                    int input = scanner.nextInt();
                        if (input != 1 && input != 2) {
                            System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu");
                            continue;
                        }
                            if (input == 1) {
                                if (random.nextInt(100) < 50) {
                                    System.out.println("\nZtratil si jen jednu pozici");
                                    pozice = pozice + 1;

                                } else {
                                    System.out.println("\n1Ziskal si pozici");
                                    pozice = pozice - 1;
                                }
                                palivo = palivo+10;
                                poskozeni =poskozeni-10;

                    }       else {
                                System.out.println("Kvuli mokre trati si byl predjet");
                                pozice = pozice+2;
                                poskozeni =poskozeni+17;
                            }
                    palivo =palivo-13;
                    break;

                }

            }
            System.out.println("\nPrestalo prset, trat uy usucha");
            System.out.println("");
            vypisStav(pozice, palivo, poskozeni, random);
        }




        // 3situace
        System.out.println("\nNa trati jsou trosky po kontaktu jiných aut.");

        while (true) {

            System.out.println("1 - Projet rychle");
            System.out.println("2 - Zpomalit");
            System.out.print("Zadejte číslo možnosti: ");

            if (scanner.hasNextInt()) {

                int input = scanner.nextInt();

                if (input != 1 && input != 2) {
                    System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu.");
                    continue;
                }

                if (input == 1) {

                    if (random.nextBoolean()) {

                        System.out.println("Projíždíš čistě.");
                        pozice =pozice-1;

                    } else {

                        System.out.println("Najel jsi na část trosek.");
                        poskozeni = poskozeni+20;
                    }

                    break;

                } else {

                    System.out.println("Projíždíš bezpečně.");
                    palivo =palivo-3;
                    break;
                }

            } else {
                System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu.");
                scanner.next();
            }
        }

        if (pozice < 1) pozice = 1;
        if (pozice > 10) pozice = 10;

        vypisStav(pozice, palivo, poskozeni, random);

        //4situace
        System.out.println("\nTým hlásí zhoršený stav auta.");

        while (true) {

            System.out.println("1) Jet do boxů");
            System.out.println("2) Pokračovat");
            System.out.print("Zadejte číslo možnosti: ");

            if (scanner.hasNextInt()) {

                int input = scanner.nextInt();

                if (input != 1 && input != 2) {
                    System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu.");
                    continue;
                }

                if (input == 1) {

                    palivo = 100;
                    poskozeni =poskozeni-30;
                    pozice =pozice+1;

                    if (poskozeni < 0) {
                        poskozeni = 0;
                    }

                    System.out.println("Mechanici auto opravili.");
                    break;

                } else {

                    palivo =palivo-10;
                    poskozeni =poskozeni+12;

                    System.out.println("Pokračuješ bez zastávky.");
                    break;
                }

            } else {
                System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu.");
                scanner.next();
            }
        }

        if (pozice < 1) pozice = 1;
        if (pozice > 10) pozice = 10;

        vypisStav(pozice, palivo, poskozeni, random);

        //5situace
        System.out.println("\nPoslední část závodu.");

        while (true) {

            System.out.println("1 - Poslední útok");
            System.out.println("2 - Dojet bezpečně");
            System.out.print("Zadejte číslo možnosti: ");

            if (scanner.hasNextInt()) {

                int input = scanner.nextInt();

                if (input != 1 && input != 2) {
                    System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu.");
                    continue;
                }

                if (input == 1) {

                    if (random.nextInt(100) < 70) {

                        pozice =pozice-2;
                        System.out.println("Risk vyšel.");

                    } else {

                        pozice =pozice+1;
                        poskozeni =poskozeni+15;

                        System.out.println("Risk nevyšel.");
                    }

                    break;

                } else {

                    System.out.println("Držíš tempo.");
                    break;
                }

            } else {
                System.out.println("Napsal jsi něco jiného než možnou možnost, zkus to znovu.");
                scanner.next();
            }
        }

        if (pozice < 1) pozice = 1;
        if (pozice > 10) pozice = 10;

        vypisStav(pozice, palivo, poskozeni, random);

        // ===== KONEC =====
        System.out.println("\n-------------------------------------");
        System.out.println("           KONEC ZÁVODU");
        System.out.println("-------------------------------------");

        if (pozice < 1) pozice = 1;
        if (pozice > 10) pozice = 10;

        System.out.println("");
        System.out.println("Motor pomalu utichá.");
        System.out.println("Projíždíš cílovou rovinkou.");
        System.out.println("Tribuny sledují poslední metry závodu.");
        System.out.println("");

        System.out.println("Finální pozice: " + pozice);
        System.out.println("Zbývající palivo: " + palivo + "%");
        System.out.println("Poškození auta: " + poskozeni + "%");
        System.out.println("");

        if (pozice == 1) {

            System.out.println("Dav šílí.");
            System.out.println("Přijíždíš do cíle jako vítěz.");
            System.out.println("Tvůj tým oslavuje.");
            System.out.println("Dokázal jsi vyhrát celý závod.");
            System.out.println("");
            System.out.println("STAL SES ŠAMPIONEM.");

        } else if (pozice <= 3) {

            System.out.println("Projíždíš cílem mezi nejlepšími.");
            System.out.println("Tým tě vítá v boxech.");
            System.out.println("Byl to tvrdý závod.");
            System.out.println("Odvážíš si skvělé umístění.");
            System.out.println("");
            System.out.println("MÍSTO NA PÓDIU.");

        } else if (pozice <= 6) {

            System.out.println("Závod byl náročný.");
            System.out.println("Auto utrpělo mnoho zásahů.");
            System.out.println("Přesto jsi závod dokončil.");
            System.out.println("");
            System.out.println("DŮLEŽITÉ BODY DO TABULKY.");

        } else {

            System.out.println("Nebyl to ideální den.");
            System.out.println("Trať byla nemilosrdná.");
            System.out.println("Ale závod jsi nevzdal.");
            System.out.println("");
            System.out.println("PŘÍŠTĚ TO MŮŽE BÝT LEPŠÍ.");
        }

        System.out.println("");
        System.out.println("======================================");
        System.out.println("        DĚKUJI ZA ODEHRÁNÍ");
        System.out.println("======================================");

        scanner.close();
    }

    //tvuj stav
    public static void vypisStav(int pozice, int palivo, int poskozeni, Random random) {

        if (pozice < 1) {
            pozice = 1;
        }

        if (pozice > 10) {
            pozice = 10;
        }

        System.out.println("\n      Tvuj stav      ");
        System.out.println("Pozice: " + pozice);
        System.out.println("Palivo: " + palivo + "%");
        System.out.println("Poškození auta: " + poskozeni + "%");

        if (poskozeni > 0 && poskozeni <= 20) {

            String[] texty = {
                    "Na autě je pár škrábanců.", "Jedna část karoserie je lehce poškozená.", "Auto bylo zasahnuto kaminkem."
            };

            System.out.println(texty[random.nextInt(texty.length)]);
        }

        if (poskozeni > 20 && poskozeni <= 50) {

            String[] texty = {
                    "Auto uz nejede jak na zacatku", "Nevypada to s autem dobre", "Karoserie se potrebuje seriozne seridit"
            };

            System.out.println(texty[random.nextInt(texty.length)]);
        }

        if (poskozeni > 50 && poskozeni <= 80) {

            String[] texty = {
                    "Řízení není úplně stabilní.",
                    "Auto vibruje při vyšší rychlosti.",
                    "Technický stav auta se zhoršuje."
            };

            System.out.println(texty[random.nextInt(texty.length)]);
        }

        if (poskozeni > 80) {

            String[] texty = {
                    "Motor zni jako motorova pila.",
                    "Auto potrebuje opravit",
                    "Mas zkriveny kola."
            };

            System.out.println(texty[random.nextInt(texty.length)]);
        }

        if (palivo < 30) {
            System.out.println("Dochazi ti palivo.");
        }

        System.out.println("------------------------");
    }
}
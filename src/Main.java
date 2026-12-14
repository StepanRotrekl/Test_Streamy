void main() {

ukol1();
}


//1
static void ukol1() {
    List<Integer> orders = List.of(120, 499, 50, 1200, 999, 300, 75, 499, 1500);
    int soucet = 0;

    for(int c : orders) {
        if (c % 3 == 0 && c > 200) {
            soucet += c;
            System.out.println(c);
        }
    }
System.out.println("Soucet: " + soucet);

}

//2
List<String> emails = List.of("ana.novak@skola.cz", "tomas@firma.com", "eva@skola.cz", "info@skola.cz", "x@y.cz", "jan.kral@firma.com");


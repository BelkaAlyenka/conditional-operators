public class Main {
    public static void main(String[] args) {
        //Задание 1
        int age = 20;
        if (age >= 18) {
            System.out.println("Если возраст человека равен "+ age +", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен "+ age +", то он не достиг совершеннолетия, нужно немного подождать");
        }
        //Задание 2
        int temperature = 5;
        if (temperature > 5) {
            System.out.println("Сегодня тепло, можно идти без шапки");
        } else { //в задаче не указано, решила, что при 5 градусах еще холодно
            System.out.println("На улице холодно, нужно надеть шапку");
        }
        //Задание 3
        int speed = 60;
        if (speed > 60) {
            System.out.println("Если скорость "+ speed +", то придется заплатить штраф");
        } else {
            System.out.println("Если скорость "+ speed +", то можно ездить спокойно");
        }
        //Задание 4
        int agePerson = 3;
        if (agePerson >= 2 && agePerson <= 6) {
            System.out.println("Если возраст человека равен "+agePerson+", то ему нужно ходить в детский сад");
        } else if (agePerson >= 7 && agePerson <= 17) {
            System.out.println("Если возраст человека равен "+agePerson+", то ему нужно ходить в школу");
        } else if (agePerson >= 18 && agePerson <= 24) {
            System.out.println("Если возраст человека равен "+agePerson+", то ему нужно ходить в университет");
        } else {
            System.out.println("Если возраст человека равен "+agePerson+", то ему нужно ходить на работу");
        }
        //Задание 5
        int ageChild = 8;
        if (ageChild < 5) {
            System.out.println("Если возраст ребенка равен "+ageChild+", то ему нельзя кататься на аттракционе");
        } else if (ageChild >= 5 && ageChild <= 14) {
            System.out.println("Если возраст ребенка равен "+ageChild+", то ему можно кататься на аттракционе в сопровождении взрослого");
        } else {
            System.out.println("Если возраст ребенка равен "+ageChild+", то ему можно кататься на аттракционе без сопровождения взрослого");
        }
        //Задание 6
        int totalSeats = 102;
        int seats = 60;
        int totalPerson = 70;

        if (totalPerson > seats && totalPerson < totalSeats) {
            int standingPeople = totalPerson-seats;
            int freePeople = totalSeats-totalPerson;
            System.out.println("Все сидячие места заняты. Всего стоячих мест занято "+standingPeople+ ". Стоячих мест свободно "+freePeople);
        }  else if (seats == totalPerson) {
           System.out.println("Все сидячие места заняты. Свободно 42 стоячих места");
        } else if (seats > totalPerson && totalPerson < totalSeats) {
            int freeSeats = seats-totalPerson;
            System.out.println("Всего занято сидячих мест "+totalPerson+". Свободно "+freeSeats+" сидячих мест, а также 42 стоячих места");
        } else {
            System.out.println("Вагон полон");
        }
        //Задание 7
        int one = 5;
        int two = 4;
        int three = 3;
        if (three > one && three > two) {
            System.out.println("Третье число больше. Оно равно "+three);
        } else if (two > one && two > three) {
            System.out.println("Второе число больше. Оно равно "+two);
        } else {
            System.out.println("Первое число больше. Оно равно "+one);
        }
    }
}
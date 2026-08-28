//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        task1 ();
        task2 ();
        task3 ();
        task4();
        task5();
        task6();
        task7();
    }
    public static void task1() {
        System.out.println("Task 1");
int age = 16;
if (age >= 18){
  System.out.println("Если возраст человека равен " + age + " то, он совершеннолетний.");
} else {
    System.out.println("Если возраст человека равен " + age + " то, он не достиг совершеннолетия, нужно немного подождать.");
}
    }
    public static void task2() {
        System.out.println("Task 2");
        int temperature = 12;
if (temperature <= 5){
    System.out.println("На улице " + temperature + " градусов, нужно надеть шапку.");
} else {
System.out.println("На улице " + temperature + " градусов, можно идти без шапки.");
}
    }
    public static void task3() {
        System.out.println("Task 3");
        int speed = 52;
if (speed <= 60) {
   System.out.println("Если скорость " + speed + " то, можно ездить спокойно.");
} else {
System.out.println("Если скорость "+ speed + " то, придется заплатить штраф.");
}
    }
    public static void task4() {
        System.out.println("Task 4");
        int age2 = 52;
        if (age2 <= 2){
            System.out.println("Если возраст человека равен "+ age2 + " , то ему нужно ходить в ясли.");
        } else if (age2 > 2 && age2 <= 6) {
            System.out.println("Если возраст человека равен "+ age2 + ", то ему нужно ходить в детский сад.");
        } else if (age2 >= 7 && age2 <= 17) {
            System.out.println("Если возраст человека равен "+ age2 + ", то ему нужно ходить в школу.");
        } else if (age2 >= 18 && age2 <= 24) {
            System.out.println("Если возраст человека равен "+ age2 + ", то ему нужно ходить в университет.");
        }else{
            System.out.println("Если возраст человека равен "+ age2 + ", то ему нужно ходить на работу.");
        }
    }
    public static void task5() {
        System.out.println("Task 5");
        int childAge = 4;
        boolean adult = false;
        if (childAge < 5){
            System.out.println("Если возраст ребенка равен "+ childAge + ", то он не может кататься на аттракционе.");
        } else if (childAge >= 5 && childAge < 14) {
        }if (adult){
System.out.println("Если возраст ребенка равен "+ childAge + " , то он может кататься на аттракционе, в сопровождении взрослого.");
        } else {
            System.out.println("Если возраст ребенка равен "  + childAge + " , то он не может кататься на аттракционе без взрослого.");
        }  if (childAge > 14){
System.out.println("Если возраст ребенка равен " + childAge + " ,то он может кататься на аттракционе без взрослого." );
        }

    }
    public static void task6() {
        System.out.println("Task 6");
        int passengers = 37;
        if (passengers < 60) {
System.out.println("Если количество пассажиров " + passengers + " , то в вагоне имеются сидячие места.");
        }else if (passengers >=60 && passengers < 102) {
            System.out.println("Если количество пассажиров " + passengers + " , то в вагоне имеются стоячие места.");
        } else {
            System.out.println("Если количество пассажиров " + passengers + " , то в вагоне нет свободных мест места.");
        }
    }
    public static void task7() {
        System.out.println("Task 7");
        int one = 5;
        int two = 20;
        int three = 10;
        if (one >= two && one >= three){
            System.out.println(one + " самое большое число.");
        }else if (two >= one && two >= three){
            System.out.println( two + " самое большое число.");
        }else{
            System.out.println( three + " самое большое число.");
        }
    }
}
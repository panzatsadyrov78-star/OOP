import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Car car = new Car();
//        car.name="bmw";
//        car.model="x5;";
//        car.colour="White";
//        car.year=2020;
//        System.out.println("---------------Car info___________");
//        System.out.println(car.name);
//        System.out.println(car.model);
//        System.out.println(car.colour);
//        System.out.println(car.year);
//        System.out.println(car.price);
//
//
//        Car car1=new Car();
//        car1.name="Toyota";
//        car1.model=" Camry";
//        car1.colour="black";
//        car1.year=2017;
//        car1.price=14000;
//        System.out.println("----------Toyota-------------");
//        System.out.println("name:    "+car1.name);
//        System.out.println("model:    "+car1.model);
//        System.out.println("colour:   "+car1.colour);
//        System.out.println("year:    "+2017);
//        System.out.println("price:    "+14000);


//        Person person=new Person();
//        person.firstName=" Aikol";
//        person.lastName="Sadyrov";
//        person.adress="Bishkek";
//        person.birthday= 2007;
//        System.out.println("______________--");
//        System.out.println(person.firstName);
//        System.out.println(person.lastName);
//        System.out.println(person.adress);
//        System.out.println(person.birthday);
//        System.out.println("----------Panzat------------");
//        person.firstName="Panzat"
//        Scanner scanner=new Scanner(System.in);
//
//        Programmer programmer=new Programmer();
//        System.out.println("name:  ");
//        programmer.name= scanner.nextLine();
//        System.out.println("surname:  ");
//        programmer.surname=scanner.nextLine();
//        System.out.println("age:  ");
//        programmer.age=scanner.nextInt();
//
//        System.out.println("first name:  "+programmer.name);
//        System.out.println("surname:  "+programmer.surname);
//        System.out.println("age:    "+programmer.age);
//
//
//        programmer.getAge();

// ---------------carDriver-------------------;
//        carDrive carDrive=new carDrive();
//        carDrive.model=" Toyota ";
//        carDrive.year=2022;
//        carDrive.engineVolum=2.5;
//
//        System.out.println(" model:  "+carDrive.model);
//        System.out.println("year:    "+ carDrive.year);
//        System.out.println("engineVolum:  "+ carDrive.engineVolum);

//        Triangle triangle=new Triangle();
//        triangle.a=4;
//        triangle.b=3;
//        triangle.c=5;
//        System.out.println("уч бурчтуктун аянты  "+triangle.area());

//        university university=new university();
//        university.name="Harvard";
//        university.adress="USA";
//        university.rating=" top ten";
//        university.students=50000;
//
//        System.out.println("Аталышы   "+ university.name);
//        System.out.println("Жайгашкан жери   "+ university.adress);
//        System.out.println("Дуйнолук рейтингде  "+ university.rating);
//        System.out.println("Студенттердин саны  "+ university.students);



//        university.name="Cambridge";
//        university.adress="Great Britain";
//        university.rating=" top ten";
//        university.students=53200;
//        System.out.println("                                 ");
//
//        System.out.println("---------------------------------");
//        System.out.println("Аталышы   "+ university.name);
//        System.out.println("Жайгашкан жери   "+ university.adress);
//        System.out.println("Дуйнолук рейтингде  "+ university.rating);
//        System.out.println("Студенттердин саны  "+ university.students);


        Flower flower1=new Flower();
        flower1.name=" Rose";
        flower1.freshness=3;
        flower1.price=200;
        flower1.pieces=1020;

        Flower flower2=new Flower();
        flower2.name=" Tulip";
        flower2.freshness=1;
        flower2.price=95;
        flower2.pieces=1000;

        Flower flower3=new Flower();
        flower3.name=" Peonies";
        flower3.freshness=1;
        flower3.price=800;
        flower3.pieces=800;

        Flower[] flowers={flower1,flower2,flower3};
        for(Flower flower:flowers){
            flower.getInfo();


        }

            if(flower1.price>flower2.price&&flower1.price>flower3.price){
                System.out.println("\n"+" Роза эн кымбат гул:   "+flower1.price+" com ");
            } else if (flower2.price>flower1.price&&flower2.price>flower3.price) {
                System.out.println(" Тюльпан эн кымбат гул:   "+flower2.price+" com ");
            }else {
                System.out.println("\n"+" Пиен эн кымбат:   "+flower3.price+" com ");
            }

//        Student21 student=new Student21("Barsbek","Koiluubyev",20);
//        System.out.println("Name: "+student.firstname+"\nlast name:  "+student.lastname+"\nAge:  "+student.age);

//        Cat cat=new Cat("Madyl",4,"Targyl");
//        System.out.println("Name:  "+cat.name+"\nAge:  "+4+"\nColour:  "+cat.colour);
//
//        Dog dog1=new Dog("Alabai",5,"White");
//                Dog dog2=new Dog("Ak Tosh",4,"black");

        }

    }



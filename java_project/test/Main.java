package test;

import geometry2d.Circle;
import geometry2d.Rectangle;
import geometry3d.Cylinder;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Программа для расчета геометрических фигур");
        
        // Создание круга с вводом от пользователя
        System.out.println("\nСоздание круга");
        System.out.print("Введите радиус круга: ");
        double circleRadius = scanner.nextDouble();
        Circle circle = new Circle(circleRadius);
        
        // Создание прямоугольника с вводом от пользователя
        System.out.println("\nСоздание прямоугольника");
        System.out.print("Введите ширину прямоугольника: ");
        double rectWidth = scanner.nextDouble();
        System.out.print("Введите высоту прямоугольника: ");
        double rectHeight = scanner.nextDouble();
        Rectangle rectangle = new Rectangle(rectWidth, rectHeight);
        
        // Показываем созданные фигуры
        System.out.println("\nСозданные фигуры");
        circle.Show();
        rectangle.Show();
        
        // Создание цилиндров с вводом высоты
        System.out.println("\nСоздание цилиндров");
        
        // Цилиндр с круглым основанием
        System.out.print("Введите высоту цилиндра с круглым основанием: ");
        double cylinder1Height = scanner.nextDouble();
        Cylinder cylinder1 = new Cylinder(circle, cylinder1Height);
        
        // Цилиндр с прямоугольным основанием
        System.out.print("Введите высоту цилиндра с прямоугольным основанием: ");
        double cylinder2Height = scanner.nextDouble();
        Cylinder cylinder2 = new Cylinder(rectangle, cylinder2Height);
        
        // Показываем цилиндры
        System.out.println("\nРезультаты");
        cylinder1.Show();
        System.out.println();
        cylinder2.Show();
        
        // Дополнительное меню для создания своих фигур
        System.out.println("\nСоздание своих фигур");
        System.out.println("Хотите создать дополнительные фигуры? (1 - да, 0 - нет)");
        int choice = scanner.nextInt();
        
        if (choice == 1) {
            System.out.println("Какую фигуру создать? (1 - круг, 2 - прямоугольник)");
            int figureType = scanner.nextInt();
            
            if (figureType == 1) {
                System.out.print("Введите радиус нового круга: ");
                double newRadius = scanner.nextDouble();
                Circle newCircle = new Circle(newRadius);
                System.out.print("Введите высоту цилиндра для этого круга: ");
                double newHeight = scanner.nextDouble();
                Cylinder newCylinder = new Cylinder(newCircle, newHeight);
                
                System.out.println("\nВаша новая фигура");
                newCylinder.Show();
            } else if (figureType == 2) {
                System.out.print("Введите ширину нового прямоугольника: ");
                double newWidth = scanner.nextDouble();
                System.out.print("Введите высоту нового прямоугольника: ");
                double newHeight = scanner.nextDouble();
                Rectangle newRectangle = new Rectangle(newWidth, newHeight);
                System.out.print("Введите высоту цилиндра для этого прямоугольника: ");
                double cylinderHeight = scanner.nextDouble();
                Cylinder newCylinder = new Cylinder(newRectangle, cylinderHeight);
                
                System.out.println("\nВаша новая фигура");
                newCylinder.Show();
            }
        }
        
        scanner.close();
        System.out.println("\nПрограмма завершена");
    }
}
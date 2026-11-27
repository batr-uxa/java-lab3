package ru.Batrakov.main;

import ru.Batrakov.task1.encapsulation.Line2;
import ru.Batrakov.task1.encapsulation.Point;
import ru.Batrakov.task1.encapsulation.Polyline;
import ru.Batrakov.task1.encapsulation.Square;
import ru.Batrakov.task2.Structure.ImmutableList;
import ru.Batrakov.task3.extend.Point3D;
import ru.Batrakov.task4.Abstract.*;

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int zadacha = 10;
        while (zadacha != 0) {
            try {
                System.out.println("Введите номер задачи:\n 1_1.6 Line\n 2_1.12 Square\n" +
                        " 3_2.1 ImmutableList\n 4_3.5 Point3D\n 5_4.5 AbsracrtPoint\n 6_5.1 Sum\n 7_7.3 Power\n 8_8.5 Fraction");
                zadacha = scanner.nextInt();
                scanner.nextLine();
                switch(zadacha) {
                    case 1: {
                        Point p1 = new Point(1, 2);
                        Point p2 = new Point(4, 6);

                        Line2 line1 = new Line2(p1, p2);
                        Line2 line2 = new Line2(p1, p2);

                        System.out.println("Одинаковая ссылка на start? " + (line1.getStart() == line2.getStart()));
                        System.out.println("Ссылка совпадает с исходной p1? " + (line1.getStart() == p1));

                        line1.setStartCoordinates(0, 0);
                        line1.setEndCoordinates(3, 4);
                        System.out.println("line1: " + line1 + ", длина = " + line1.distance());
                        System.out.println("line2 не изменилась: " + line2);

                        System.out.println("Начало line1: (" + line1.getStartX() + ", " + line1.getStartY() + ")");
                        System.out.println("Конец line1: (" + line1.getEndX() + ", " + line1.getEndY() + ")");
                        break;
                    }
                    case 2: {
                        Square square = new Square(5, 3, 23);
                        System.out.println("1. " + square);

                        Polyline polyline = square.toPolyline();
                        System.out.println("2. " + polyline);

                        System.out.println("3. Начальная длина ломаной: " + polyline.getLength());

                        polyline.moveLastPoint(15, 25);
                        System.out.println("4. После сдвига последней точки: " + polyline);

                        System.out.println("5. Новая длина ломаной: " + polyline.getLength());
                        break;
                    }
                    case 3: {
                        ImmutableList listByArgs = new ImmutableList(10, 20, 30, 40);
                        int[] rawArray = {5, 15, 25};
                        ImmutableList listByArray = new ImmutableList(rawArray);

                        rawArray[0] = 999;

                        ImmutableList copiedList = new ImmutableList(listByArgs);

                        ImmutableList emptyList = new ImmutableList();

                        System.out.println("listByArgs: " + listByArgs + ", размер: " + listByArgs.size() + ", пуст: " + listByArgs.isEmpty());
                        System.out.println("listByArray: " + listByArray + ", размер: " + listByArray.size());
                        System.out.println("copiedList: " + copiedList);
                        System.out.println("emptyList: " + emptyList + ", пуст: " + emptyList.isEmpty() + ", размер: " + emptyList.size());

                        System.out.println("Элемент с индексом 1 в listByArgs: " + listByArgs.get(1));
                        listByArgs.set(1, 200);
                        System.out.println("После замены индекса 1 на 200: " + listByArgs);

                        int[] snapshot = listByArgs.toArray();
                        snapshot[0] = -1;
                        System.out.println("Массив из toArray(): " + Arrays.toString(snapshot));
                        System.out.println("listByArgs после изменения snapshot: " + listByArgs);

                        try {
                            listByArgs.get(10);
                        } catch (IndexOutOfBoundsException e) {
                            System.out.println("Поймана ожидаемая ошибка: " + e.getMessage());
                        }
                        break;
                    }
                    case 4:{
                        Point3D point = new Point3D(3, 5, 8);
                        System.out.println(point);
                        break;
                    }
                    case 5: {
                        AbstractPoint p1 = new ColoredPoint(new Point1D(3), "красный");

                        Point3D base3D = new Point3D(4, 2, 5);
                        AbstractPoint p2 = new TimedPoint(new Point3DAdapter(base3D), "11:00");

                        Point base2D = new Point(7, 7);
                        AbstractPoint p3 = new ColoredPoint(
                                new TimedPoint(new Point2DAdapter(base2D), "15:35"),
                                "желтый"
                        );

                        System.out.println(p1);
                        System.out.println(p2);
                        System.out.println(p3);
                        break;
                    }
                    case 6:{
                        double res1 = NumberOperations.sum(new IntVal(2), new FractionVal(3, 5), new DoubleVal(2.3));
                        double res2 = NumberOperations.sum(new DoubleVal(3.6), new FractionVal(49, 12), new IntVal(3), new FractionVal(3, 2));
                        double res3 = NumberOperations.sum(new FractionVal(1, 3), new IntVal(1));

                        System.out.println("1) 2 + 3/5 + 2.3 = " + res1);
                        System.out.println("2) 3.6 + 49/12 + 3 + 3/2 = " + res2);
                        System.out.println("3) 1/3 + 1 = " + res3);
                        break;
                    }
                    case 7:{
                        System.out.print("Введите число X: ");
                        String xStr = scanner.nextLine();
                        System.out.print("Введите степень Y: ");
                        String yStr = scanner.nextLine();

                        double result = СalculatePower.calculatePower(xStr, yStr);
                        System.out.println("Результат: " + result);
                        break;
                    }
                    case 8: {
                        Line2 original = new Line2(1, 2, 3, 4);
                        Line2 cloned = original.clone();

                        System.out.println("Оригинал: " + original);
                        System.out.println("Клон: " + cloned);

                        original.setStartCoordinates(10, 10);

                        System.out.println("После изменения оригинала:");
                        System.out.println("Оригинал: " + original);
                        System.out.println("Клон (не должен измениться): " + cloned);
                       break;
                    }

                }

            }
            catch (Exception e) {
                System.out.println("Неверный ввод");
                scanner.next();
            }
        }
    }
}
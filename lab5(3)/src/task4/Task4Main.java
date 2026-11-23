package task4;

import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import java.util.Queue;

public final class Task4Main{
    public static void main(String[] args){
        Queue<String> courses = new ArrayDeque<>(1);
        // добавление в очередь 
        boolean queueOffer = courses.offer("JAVA-101");
        boolean queueAdd =  courses.add("DB-201");
        courses.add("ALG-301");
        System.out.println("Success offer : " + queueOffer + ". Success add : " + queueAdd);
        System.out.println(courses.toString());
        //первый элемент очереди
        String queueElement = courses.element();
        String queuePeek = courses.peek();
        System.out.println("Element : " + queueElement + ". Peek : " + queuePeek);
        System.out.println("Size : " + courses.size());
        // удаление из очереди
        String queuePoll = courses.poll();
        String queueRemove = courses.remove();
        courses.poll();
        System.out.println("Poll : " + queuePoll + ". Remove : " + queueRemove + ". Queue is empty : " + courses.isEmpty());
        // не удачные поведения методов очереди
        String queuePollUnsuccessful = courses.poll();
        String queuePeekUnsuccessful = courses.peek();
        System.out.println("QueuePollUnsuccessful : " + queuePollUnsuccessful +  ". QueuePeekUnsuccessful : " + queuePeekUnsuccessful);
        try { courses.remove(); }
        catch(NoSuchElementException e) { System.out.print("QueueRemoveUnsuccessful throw : " + e.getClass().getSimpleName());}    
        try { courses.element(); }
        catch(NoSuchElementException e) { System.out.println(". QueueElementUnsuccessful throw : " + e.getClass().getSimpleName());}
        
    }
}

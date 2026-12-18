package networkAssigment;


public class NetworkingAssignment {

    public static void main(String[] args) {

        PacketQueue pq = new PacketQueue();

        System.out.println("NETWORK PACKET QUEUE MANAGEMENT");

        System.out.println("\nSTEP 1");

        System.out.println("Initial Size: " + pq.size());
        System.out.println("Is Empty: " + pq.isEmpty());

        pq.dequeue();

        Packet p101 = new Packet("192.168.1.10", "192.168.1.20", "TCP");
        Packet p102 = new Packet("192.168.1.11", "192.168.1.21", "UDP");
        Packet p103 = new Packet("192.168.1.12", "192.168.1.22", "ICMP");
        Packet p104 = new Packet("192.168.1.13", "192.168.1.23", "TCP");
        Packet p105 = new Packet("192.168.1.14", "192.168.1.24", "UDP");
        Packet p106 = new Packet("192.168.1.15", "192.168.1.25", "TCP");
        Packet p107 = new Packet("192.168.1.16", "192.168.1.26", "ICMP");

        System.out.println("\nSTEP 2");

        pq.enqueue(p101);
        pq.enqueue(p102);
        pq.enqueue(p103);
        pq.enqueue(p104);

        System.out.println("Size: " + pq.size());
        System.out.println("Is Full: " + pq.isFull());
        System.out.println("Capacity: " + pq.getCapacity());

        System.out.println("\nSTEP 3");

        pq.dequeue();
        pq.dequeue();

        System.out.println("Size: " + pq.size());

        System.out.println("\nSTEP 4");

        pq.enqueue(p105);
        pq.enqueue(p106);

        System.out.println("Size: " + pq.size());
        System.out.println("Front: " + pq.getFront());
        System.out.println("Rear: " + pq.getRear());

        System.out.println("\nSTEP 5");

        pq.enqueue(p107);

        System.out.println("Size: " + pq.size());
        System.out.println("Capacity: " + pq.getCapacity());

        System.out.println("\nSTEP 6");

        pq.displayAll();

        System.out.println("\nRemoving all packets:");

        while (!pq.isEmpty()) {
            pq.dequeue();
        }

        System.out.println("Final Size: " + pq.size());
        System.out.println("Is Empty: " + pq.isEmpty());

        System.out.println("\nSTEP 7");

        pq.enqueue(p103);
        pq.enqueue(p104);

        System.out.println("Before Expansion:");

        pq.displayAll();

        int oldSize = pq.size();
        int oldCapacity = pq.getCapacity();

        System.out.println("Old Capacity: " + oldCapacity);
        System.out.println("Old Size: " + oldSize);

        pq.expandCapacity();

        System.out.println("New Capacity: " + pq.getCapacity());
        System.out.println("New Size: " + pq.size());

        System.out.println("Size Unchanged: " + (oldSize == pq.size()));

        System.out.println("After Expansion:");

        pq.displayAll();
    }
}

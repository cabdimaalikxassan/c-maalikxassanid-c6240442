package networkAssigment;


class Packet {

    private static int nextId = 101;

    String packetId;
    String sourceIP;
    String destinationIP;
    String protocol;

    Packet(String sourceIP, String destinationIP, String protocol) {

        if (!isValidIPv4(sourceIP) || !isValidIPv4(destinationIP)) {
            throw new IllegalArgumentException("Invalid IPv4 address!");
        }

        protocol = protocol.toUpperCase();

        if (!protocol.equals("TCP") &&
                !protocol.equals("UDP") &&
                !protocol.equals("ICMP")) {
            throw new IllegalArgumentException("Invalid protocol!");
        }

        this.packetId = "P" + nextId++;
        this.sourceIP = sourceIP;
        this.destinationIP = destinationIP;
        this.protocol = protocol;
    }

    static boolean isValidIPv4(String ip) {

        String[] parts = ip.split("\\.", -1);

        if (parts.length != 4) return false;

        for (String part : parts) {

            if (part.isEmpty()) return false;

            for (char c : part.toCharArray()) {
                if (!Character.isDigit(c)) return false;
            }

            try {
                int number = Integer.parseInt(part);

                if (number < 0 || number > 255) return false;

            } catch (NumberFormatException e) {
                return false;
            }
        }

        return true;
    }

    public String toString() {

        return packetId +
                " | Source IP: " + sourceIP +
                " | Destination IP: " + destinationIP +
                " | Protocol: " + protocol;
    }
}
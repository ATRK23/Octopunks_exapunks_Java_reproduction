public class Link {
    private final int hostId1;
    private final int hostId2;
    private final int port1;
    private final int port2;

    public Link(int hostId1, int hostId2, int port1, int port2) {
        this.hostId1 = hostId1;
        this.hostId2 = hostId2;
        this.port1 = port1;
        this.port2 = port2;
    }

    public int getHostId1() {
        return hostId1;
    }

    public int getHostId2() {
        return hostId2;
    }

    public int getPort1() {
        return port1;
    }

    public int getPort2() {
        return port2;
    }
}

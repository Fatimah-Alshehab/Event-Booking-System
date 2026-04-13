package demoxxx;



class Ticket {
    private Event event;
    private int quantity;

    public Ticket(Event event, int quantity) {
        this.event = event;
        this.quantity = quantity;
    }

    Ticket() {
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

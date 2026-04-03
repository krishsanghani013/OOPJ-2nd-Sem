class ParentObject {
    String message;

    ParentObject(String message) {
        this.message = message;
    }

    void showMessage() {
        System.out.println("Parent says: " + message);
    }
}

class ChildObject extends ParentObject {
    ChildObject(String message) {
        super(message);
    }

    @Override
    void showMessage() {
        super.showMessage();
        System.out.println("Child adds: I remember what my parent said.");
    }

    void tellAboutParent() {
        System.out.println("Using super to reach the parent message:");
        super.showMessage();
    }
}

class SuperKeywordDemo {
    public static void main(String[] args) {
        ChildObject child = new ChildObject("Keep trying and learn Java.");
        child.showMessage();
        child.tellAboutParent();
    }
}

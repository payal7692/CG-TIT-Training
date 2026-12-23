public class AccessRightsChecker {

    public static void main(String[] args) {

        int permissionCode = 5;

        int view = 1;
        int edit = 2;
        int delete = 4;

        System.out.println("View: " +
                ((permissionCode & view) != 0 ? "Yes" : "No"));

        System.out.println("Edit: " +
                ((permissionCode & edit) != 0 ? "Yes" : "No"));

        System.out.println("Delete: " +
                ((permissionCode & delete) != 0 ? "Yes" : "No"));
    }
}


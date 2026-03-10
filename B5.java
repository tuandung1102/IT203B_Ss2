interface UserActions {
    default void logActivity(String activity) {
        System.out.println("User log: " + activity);
    }
}

interface AdminActions {
    default void logActivity(String activity) {
        System.out.println("Admin log: " + activity);
    }
}

class SuperAdmin implements UserActions, AdminActions {

    @Override
    public void logActivity(String activity) {
        AdminActions.super.logActivity(activity); 
    }
}

public class B5 {
    public static void main(String[] args) {
        SuperAdmin superadmin = new SuperAdmin();
        superadmin.logActivity("Xóa tài khoản người dùng");
    }
}
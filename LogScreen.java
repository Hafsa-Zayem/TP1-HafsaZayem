public class LogScreen {
        private String username;
        private String password;
        
        public void login(String user, String pass) {
            this.username = user;
            this.password = pass;
            System.out.println("User logged in: " + username);
        }
        
        public String getUsername() {
            return username;
        }
        
        public void setUsername(String username) {
            this.username = username;
        }
    }
    


import java.util.ArrayList;
import java.util.List;

public class Utente {

        private String username;
        private String password;
        private List<ToDo> todos;

        Utente( String username, String password){
            this.username = username;
            this.password = password;
            this.todos = new ArrayList<>();
        }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }


    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public List<ToDo> getTodos() { return todos; }

    public void setTodos(List<ToDo> todos) { this.todos = todos; }

    public void aggiungiToDo(ToDo todo) {
        todos.add(todo);
    }

    public void rimuoviToDo(ToDo todo) {
        todos.remove(todo);
    }


    public ToDo cercaToDo(String titolo) {
        for (ToDo t : todos) {
            if (t.getTitolo().equalsIgnoreCase(titolo)) {
                return t;
            }
        }
        return null;
    }

    public String toString() {
        return "👤 Username: " + username;
    }
}

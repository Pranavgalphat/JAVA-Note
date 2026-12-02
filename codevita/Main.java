package codevita;


import java.util.*;

public class Main {

    static class Command {
        int existing, newCube;
        String direction;

        Command(int existing, int newCube, String direction) {
            this.existing = existing;
            this.newCube = newCube;
            this.direction = direction;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Command> commands = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int existing = sc.nextInt();
            int newCube = sc.nextInt();
            String direction = sc.next();

            commands.add(new Command(existing, newCube, direction));
        }

        int target = sc.nextInt();

        // Sort commands
        commands.sort((a, b) -> {
            if (a.existing != b.existing)
                return a.existing - b.existing;
            return a.newCube - b.newCube;
        });

        // Cube number -> coordinate
        HashMap<Integer, String> position = new HashMap<>();

        // Coordinate -> cube number
        HashMap<String, Integer> grid = new HashMap<>();

        position.put(1, "0,0");
        grid.put("0,0", 1);

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (Command c : commands) {

            if (!position.containsKey(c.existing))
                continue;

            String[] parts = position.get(c.existing).split(",");
            int x = Integer.parseInt(parts[0]);
            int y = Integer.parseInt(parts[1]);

            int nx = x, ny = y;

            switch (c.direction.toLowerCase()) {
                case "top":
                    nx = x - 1;
                    break;

                case "down":
                    nx = x + 1;
                    break;

                case "left":
                    ny = y - 1;
                    break;

                case "right":
                    ny = y + 1;
                    break;
            }

            String newPos = nx + "," + ny;

            // Remove old cube if occupied
            if (grid.containsKey(newPos)) {
                int oldCube = grid.get(newPos);
                position.remove(oldCube);
            }

            // Place new cube
            position.put(c.newCube, newPos);
            grid.put(newPos, c.newCube);
        }

        if (!position.containsKey(target)) {
            System.out.println("-1 -1 -1 -1");
            return;
        }

        String[] parts = position.get(target).split(",");
        int x = Integer.parseInt(parts[0]);
        int y = Integer.parseInt(parts[1]);

        System.out.println(
                grid.getOrDefault((x - 1) + "," + y, -1) + " " +
                        grid.getOrDefault((x + 1) + "," + y, -1) + " " +
                        grid.getOrDefault(x + "," + (y - 1), -1) + " " +
                        grid.getOrDefault(x + "," + (y + 1), -1)
        );
    }
}
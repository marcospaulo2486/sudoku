
import ui.custom.screen.MainScreen;

import java.util.stream.Stream;

import static java.util.stream.Collectors.toMap;

public class Main_app {

    public static void main(String[] args) {
        final var gameConfig = Stream.of(args)
                .collect(toMap(
                        k -> k.split(";")[0] + "," + k.split(";")[1], // Formato "i,j"
                        v -> v.split(";")[2] + "," + v.split(";")[3]  // Formato "expected,fixed"
                ));
        var mainsScreen = new MainScreen(gameConfig);
        mainsScreen.buildMainScreen();

}}

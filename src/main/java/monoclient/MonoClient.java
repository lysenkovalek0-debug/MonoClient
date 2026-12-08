
package monoclient;

import net.fabricmc.api.ClientModInitializer;

public class MonoClient implements ClientModInitializer {

    public static final String NAME = "MonoClient";
    public static final String VERSION = "1.0.0";

    @Override
    public void onInitializeClient() {
        System.out.println(
            "MonoClient Ice Blue Edition loaded!"
        );
    }
}

package kitejs.fabric;

import kitejs.utils.BeamRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelSubmitContext;

// Fabric render hook: hands Fabric's level render context to the shared beam renderer.
public class FabricBeamRenderer implements LevelRenderEvents.CollectSubmits {
    @Override
    public void collectSubmits(LevelSubmitContext context) {
        BeamRenderer.render(context.poseStack(), context.submitNodeCollector());
    }
}

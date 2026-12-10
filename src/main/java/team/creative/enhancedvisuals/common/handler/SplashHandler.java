package team.creative.enhancedvisuals.common.handler;

import org.jetbrains.annotations.Nullable;

import net.minecraft.world.entity.player.Player;
import team.creative.creativecore.CreativeCore;
import team.creative.creativecore.common.config.api.CreativeConfig;
import team.creative.creativecore.common.config.premade.DecimalMinMax;
import team.creative.creativecore.common.config.premade.IntMinMax;
import team.creative.creativecore.common.config.premade.curve.DecimalCurve;
import team.creative.enhancedvisuals.api.VisualHandler;
import team.creative.enhancedvisuals.api.event.SplashEvent;
import team.creative.enhancedvisuals.api.type.VisualType;
import team.creative.enhancedvisuals.api.type.VisualTypeBlur;

public class SplashHandler extends VisualHandler {
    
    @CreativeConfig
    public IntMinMax duration = new IntMinMax(10, 10);
    
    @CreativeConfig
    public DecimalMinMax intensity = new DecimalMinMax(5, 10);
    
    @CreativeConfig
    public VisualType blur = new VisualTypeBlur("blur");
    
    public boolean wasInWater = false;
    
    @Override
    public void tick(@Nullable Player player) {
        if (player != null) {
            boolean isInWater = player.isUnderWater();
            if (isInWater != wasInWater) {
                SplashEvent event = new SplashEvent(player);
                CreativeCore.loader().postForge(event);
                if (!event.isCanceled())
                    addVisualFadeOut(blur, this, new DecimalCurve(random(), duration, intensity));
            }
            wasInWater = isInWater;
            
        }
    }
    
}

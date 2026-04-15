// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design;

import binnie.design.api.IDesign;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.core.machines.errors.ErrorStateRegistry;
import binnie.design.gui.DesignErrorCode;
import binnie.design.api.DesignAPI;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.util.Objects;
import binnie.design.api.IDesignManager;
import javax.annotation.Nullable;
import binnie.core.machines.inventory.ValidatorSprite;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "binniedesign", name = "Binnie's Design", version = "2.5.1.203", acceptedMinecraftVersions = "[1.12.2,1.13)", dependencies = "required-after:binniecore;")
public class Design
{
    @Mod.Instance("binniedesign")
    public static Design instance;
    @Nullable
    private static ValidatorSprite spritePolish;
    @Nullable
    private static IDesignManager designManager;
    
    public static IDesignManager getDesignManager() {
        Objects.requireNonNull(Design.designManager);
        return Design.designManager;
    }
    
    public static ValidatorSprite getSpritePolish() {
        Objects.requireNonNull(Design.spritePolish);
        return Design.spritePolish;
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        DesignAPI.manager = (Design.designManager = new DesignerManager());
        Design.spritePolish = new ValidatorSprite("binniedesign", "validator/polish.0", "validator/polish.1");
        for (final DesignErrorCode errorCode : DesignErrorCode.values()) {
            ErrorStateRegistry.registerErrorState(errorCode);
        }
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        final IDesignManager designManager = getDesignManager();
        for (final EnumDesign design : EnumDesign.values()) {
            designManager.registerDesign(design.ordinal(), design);
        }
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.IModel;
import appeng.client.render.model.BiometricCardModel;
import appeng.bootstrap.IItemRendering;
import net.minecraft.util.ResourceLocation;
import appeng.bootstrap.ItemRenderingCustomizer;

public class ToolBiometricCardRendering extends ItemRenderingCustomizer
{
    private static final ResourceLocation MODEL;
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IItemRendering rendering) {
        rendering.builtInModel("models/item/builtin/biometric_card", (IModel)new BiometricCardModel());
        rendering.model(new ModelResourceLocation(ToolBiometricCardRendering.MODEL, "inventory")).variants(ToolBiometricCardRendering.MODEL);
    }
    
    static {
        MODEL = new ResourceLocation("appliedenergistics2", "builtin/biometric_card");
    }
}

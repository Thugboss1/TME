// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import blusunrize.immersiveengineering.api.shader.ShaderCase;
import blusunrize.immersiveengineering.api.shader.ShaderCaseMinecart;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.api.shader.IShaderItem;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraft.client.model.ModelBox;
import java.util.ArrayList;
import net.minecraft.client.model.ModelBase;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import net.minecraft.client.model.ModelMinecart;

public class ModelShaderMinecart extends ModelMinecart
{
    public static HashMap<Integer, ItemStack> shadedCarts;
    public static boolean rendersReplaced;
    public ModelRenderer[] sideModelsMirrored;
    
    public ModelShaderMinecart(final ModelMinecart model) {
        this.sideModelsMirrored = new ModelRenderer[7];
        this.field_78154_a = ClientUtils.copyModelRenderers((ModelBase)model, model.field_78154_a);
        this.sideModelsMirrored = ClientUtils.copyModelRenderers((ModelBase)model, model.field_78154_a);
        this.sideModelsMirrored[4].field_78809_i = true;
        final ArrayList<ModelBox> newCubes = new ArrayList<ModelBox>();
        for (final ModelBox cube : this.sideModelsMirrored[4].field_78804_l) {
            newCubes.add(new ModelBox(this.sideModelsMirrored[4], 0, 0, cube.field_78252_a, cube.field_78250_b, cube.field_78251_c, (int)(cube.field_78248_d - cube.field_78252_a), (int)(cube.field_78249_e - cube.field_78250_b), (int)(cube.field_78246_f - cube.field_78251_c), 0.0f));
        }
        this.sideModelsMirrored[4].field_78804_l = newCubes;
    }
    
    public void func_78088_a(final Entity entity, final float f0, final float f1, final float f2, final float f3, final float f4, final float f5) {
        ShaderCase sCase = null;
        ItemStack shader = ItemStack.field_190927_a;
        if (ModelShaderMinecart.shadedCarts.containsKey(entity.func_145782_y())) {
            shader = ModelShaderMinecart.shadedCarts.get(entity.func_145782_y());
            if (shader != null && !shader.func_190926_b() && shader.func_77973_b() instanceof IShaderItem) {
                sCase = ((IShaderItem)shader.func_77973_b()).getShaderCase(shader, null, "immersiveengineering:minecart");
            }
        }
        if (sCase != null) {
            GlStateManager.func_179147_l();
            OpenGlHelper.func_148821_a(770, 771, 0, 1);
            this.field_78154_a[5].field_78797_d = 4.0f - f2;
            this.sideModelsMirrored[5].field_78797_d = 4.0f - f2;
            for (int part = 0; part < this.field_78154_a.length - 1; ++part) {
                if (this.field_78154_a[part] != null) {
                    final float scale = 1.0f;
                    final ShaderCase.ShaderLayer[] layers = sCase.getLayers();
                    for (int pass = 0; pass < layers.length; ++pass) {
                        if (sCase.renderModelPartForPass(shader, null, "" + part, pass)) {
                            final int col = sCase.getARGBColourModifier(shader, null, "" + part, pass);
                            final boolean upScale = pass != layers.length - 2;
                            GlStateManager.func_179152_a(scale, scale, scale);
                            GlStateManager.func_179131_c((col >> 16 & 0xFF) / 255.0f, (col >> 8 & 0xFF) / 255.0f, (col & 0xFF) / 255.0f, (col >> 24 & 0xFF) / 255.0f);
                            ClientUtils.mc().func_110434_K().func_110577_a(sCase.getReplacementSprite(shader, null, "" + part, pass));
                            if (layers[pass].isDynamicLayer()) {
                                layers[pass].modifyRender(true, (float)part);
                            }
                            if (((ShaderCaseMinecart)sCase).mirrorSideForPass[pass]) {
                                this.sideModelsMirrored[part].func_78785_a(f5);
                            }
                            else {
                                this.field_78154_a[part].func_78785_a(f5);
                            }
                            if (layers[pass].isDynamicLayer()) {
                                layers[pass].modifyRender(false, (float)part);
                            }
                            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                            GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f / scale);
                        }
                    }
                }
            }
            GlStateManager.func_179084_k();
        }
        else {
            super.func_78088_a(entity, f0, f1, f2, f3, f4, f5);
        }
    }
    
    static {
        ModelShaderMinecart.shadedCarts = new HashMap<Integer, ItemStack>();
        ModelShaderMinecart.rendersReplaced = false;
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.XUItemFlat;

public class ItemEnderShard extends XUItemFlat
{
    @SideOnly(Side.CLIENT)
    String[] tex;
    
    public ItemEnderShard() {
        this.func_77625_d(8);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        this.tex = new String[8];
        for (int i = 1; i <= 8; ++i) {
            this.tex[i - 1] = "endershards/endershard_" + i;
            Textures.register(this.tex[i - 1]);
        }
    }
    
    @Override
    public int getMaxMetadata() {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getTexture(@Nullable final ItemStack itemStack, final int renderPass) {
        int size;
        if (StackHelper.isNull(itemStack)) {
            size = 1;
        }
        else {
            size = StackHelper.getStacksize(itemStack);
            if (size < 1 || size > 8) {
                size = 1;
            }
        }
        return this.tex[size - 1];
    }
}

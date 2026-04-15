// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import com.google.gson.JsonElement;
import java.util.Map;
import net.minecraft.util.EnumFacing;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.util.ResourceLocation;

public class TextureSet
{
    public static final TextureSet DEFAULT;
    public final ResourceLocation[] textures;
    
    public static TextureSet of(final String v) {
        final TextureSet set = new TextureSet();
        final Map<String, String> map = StringUtils.parse(StringUtils.TEMP_MAP, v);
        String s = map.get("all");
        if (s != null) {
            final ResourceLocation tex = new ResourceLocation(s);
            for (int i = 0; i < 6; ++i) {
                set.textures[i] = tex;
            }
        }
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            s = map.get(facing.func_176610_l());
            if (s != null) {
                set.textures[facing.ordinal()] = new ResourceLocation(s);
            }
        }
        return set;
    }
    
    public static TextureSet of(final JsonElement json) {
        return of(json.getAsString());
    }
    
    public static TextureSet of(final IBlockState state) {
        return TextureSet.DEFAULT;
    }
    
    private TextureSet() {
        this.textures = new ResourceLocation[6];
    }
    
    @Nullable
    public ResourceLocation getTexture(final EnumFacing face) {
        return this.textures[face.ordinal()];
    }
    
    public Collection<ResourceLocation> getTextures() {
        final List<ResourceLocation> list = new ArrayList<ResourceLocation>();
        for (int i = 0; i < 6; ++i) {
            if (this.textures[i] != null) {
                list.add(this.textures[i]);
            }
        }
        return list;
    }
    
    static {
        DEFAULT = of("all=blocks/planks_oak");
    }
}

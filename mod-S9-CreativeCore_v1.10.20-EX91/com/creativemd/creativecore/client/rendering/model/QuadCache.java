// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.model;

import net.minecraftforge.client.model.pipeline.LightUtil;
import java.util.ArrayList;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class QuadCache
{
    private int v;
    public VertexFormat format;
    public final ArrayList<int[]> quadDatas;
    private int[] quadData;
    
    public QuadCache(final VertexFormat format) {
        this.v = 0;
        this.quadDatas = new ArrayList<int[]>();
        this.format = format;
    }
    
    public void addCache(final int index, final float... cache) {
        if (this.quadData == null) {
            this.quadData = new int[this.format.func_177338_f()];
        }
        LightUtil.pack(cache, this.quadData, this.format, this.v, index);
        if (index == this.format.func_177345_h() - 1) {
            ++this.v;
            if (this.v == 4) {
                this.quadDatas.add(this.quadData);
                this.quadData = null;
                this.v = 0;
            }
        }
    }
}

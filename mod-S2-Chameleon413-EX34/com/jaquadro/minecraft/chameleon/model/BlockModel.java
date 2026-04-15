// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.model;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;

@SideOnly(Side.CLIENT)
public abstract class BlockModel implements IBakedModel
{
    ItemTransformVec3f transformGui;
    ItemTransformVec3f transformFirstRight;
    ItemTransformVec3f transformFirstLeft;
    ItemTransformVec3f transformThirdRight;
    ItemTransformVec3f transformThirdLeft;
    ItemTransformVec3f transformHead;
    ItemTransformVec3f transformFixed;
    ItemTransformVec3f transformGround;
    ItemCameraTransforms transform;
    
    public BlockModel() {
        this.transformGui = new ItemTransformVec3f(new Vector3f(30.0f, 225.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.625f, 0.625f, 0.625f));
        this.transformFirstRight = new ItemTransformVec3f(new Vector3f(0.0f, 45.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.4f, 0.4f, 0.4f));
        this.transformFirstLeft = new ItemTransformVec3f(new Vector3f(0.0f, 225.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.4f, 0.4f, 0.4f));
        this.transformThirdRight = new ItemTransformVec3f(new Vector3f(75.0f, 45.0f, 0.0f), new Vector3f(0.0f, 0.15f, 0.0f), new Vector3f(0.375f, 0.375f, 0.375f));
        this.transformThirdLeft = new ItemTransformVec3f(new Vector3f(75.0f, 225.0f, 0.0f), new Vector3f(0.0f, 0.15f, 0.0f), new Vector3f(0.375f, 0.375f, 0.375f));
        this.transformHead = new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.5f, 0.5f, 0.5f));
        this.transformFixed = new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.5f, 0.5f, 0.5f));
        this.transformGround = new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.25f, 0.25f, 0.25f));
        this.transform = new ItemCameraTransforms(this.transformThirdLeft, this.transformThirdRight, this.transformFirstLeft, this.transformFirstRight, this.transformHead, this.transformGui, this.transformGround, this.transformFixed);
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.transform;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    public VertexFormat getFormat() {
        return DefaultVertexFormats.field_176599_b;
    }
}

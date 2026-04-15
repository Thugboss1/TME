// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.inconnect;

import com.zeitheron.hammercore.client.model.mc.BakedConnectV3Model;
import com.zeitheron.hammercore.client.model.mc.BakedConnectV2Model;
import com.zeitheron.hammercore.client.model.mc.BakedConnectModel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;

public enum EnumConnTexVersion
{
    V1(1) {
        @SideOnly(Side.CLIENT)
        @Override
        public IBakedModel create(final IBlockState state) {
            return (IBakedModel)new BakedConnectModel(state);
        }
    }, 
    V2(1) {
        @SideOnly(Side.CLIENT)
        @Override
        public IBakedModel create(final IBlockState state) {
            return (IBakedModel)new BakedConnectV2Model(state);
        }
    }, 
    V3(2) {
        @SideOnly(Side.CLIENT)
        @Override
        public IBakedModel create(final IBlockState state) {
            return (IBakedModel)new BakedConnectV3Model(state);
        }
    };
    
    final int layers;
    
    private EnumConnTexVersion(final int layers) {
        this.layers = layers;
    }
    
    @SideOnly(Side.CLIENT)
    public IBakedModel create(final IBlockState state) {
        return null;
    }
    
    public int getLayers() {
        return this.layers;
    }
}

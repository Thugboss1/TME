// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks.multipart;

import com.zeitheron.hammercore.api.mhb.ICubeManager;
import com.zeitheron.hammercore.api.mhb.BlockTraceable;
import com.zeitheron.hammercore.internal.init.BlocksHC;
import com.zeitheron.hammercore.api.mhb.IRayCubeRegistry;
import com.zeitheron.hammercore.api.mhb.RaytracePlugin;
import com.zeitheron.hammercore.api.mhb.IRayRegistry;

@RaytracePlugin
public class HammerCoreRaytracePlugin implements IRayRegistry
{
    @Override
    public void registerCubes(final IRayCubeRegistry cube) {
        final BlockMultipart multipart = BlocksHC.MULTIPART;
        cube.bindBlockCubeManager(multipart, multipart);
    }
}

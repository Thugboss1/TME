// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.gl.shading;

import java.util.Iterator;
import java.nio.charset.StandardCharsets;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;
import java.io.InputStream;
import com.zeitheron.hammercore.utils.base.IThrowableSupplier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ShaderSource
{
    String toString;
    IThrowableSupplier<InputStream, IOException> ioGenerator;
    
    public ShaderSource(final ResourceLocation path) {
        this(() -> Minecraft.func_71410_x().func_110442_L().func_110536_a(path).func_110527_b());
        this.toString = "resource='" + path + '\'';
    }
    
    public ShaderSource(final IThrowableSupplier<InputStream, IOException> ioGenerator) {
        this.ioGenerator = ioGenerator;
        this.toString = "ioGenerator=" + ioGenerator;
    }
    
    public String read(final List<ShaderVar> variables) {
        String str = "";
        try (final InputStream in = this.ioGenerator.get()) {
            str = new String(IOUtils.pipeOut(in), StandardCharsets.UTF_8);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        for (final ShaderVar var : variables) {
            str = str.replaceAll("#variable " + var.key, var.getValue()).replaceAll("%" + var.key + "%", var.getValue());
        }
        return str;
    }
    
    @Override
    public String toString() {
        return "ShaderSource{" + this.toString + "}";
    }
}

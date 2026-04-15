// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.helper;

import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import com.google.gson.JsonElement;
import java.nio.charset.StandardCharsets;
import java.io.InputStream;
import org.apache.commons.io.IOUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;

public class ResourceUtils
{
    public static IResource getResource(final ResourceLocation resource) throws IOException {
        return Minecraft.func_71410_x().func_110442_L().func_110536_a(resource);
    }
    
    public static byte[] getAsBytes(final ResourceLocation resource) throws IOException {
        try (final BufferedInputStream in = new BufferedInputStream(getResource(resource).func_110527_b())) {
            return IOUtils.toByteArray((InputStream)in);
        }
    }
    
    public static String getAsString(final ResourceLocation resource) throws IOException {
        try (final BufferedInputStream in = new BufferedInputStream(getResource(resource).func_110527_b())) {
            return IOUtils.toString((InputStream)in, StandardCharsets.UTF_8);
        }
    }
    
    public static JsonElement getAsJson(final ResourceLocation resource) throws IOException {
        try (final BufferedReader in = new BufferedReader(new InputStreamReader(getResource(resource).func_110527_b()))) {
            return JsonUtils9.PARSER.parse((Reader)in);
        }
    }
}

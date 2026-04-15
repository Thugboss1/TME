// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture.gif;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import java.awt.Graphics2D;
import org.w3c.dom.NodeList;
import javax.imageio.metadata.IIOMetadata;
import it.unimi.dsi.fastutil.ints.IntList;
import javax.imageio.stream.ImageInputStream;
import java.util.Hashtable;
import java.awt.image.WritableRaster;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Color;
import javax.imageio.metadata.IIOMetadataNode;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import java.awt.image.BufferedImage;
import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;
import com.zeitheron.hammercore.client.utils.texture.TexLocUploader;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import com.zeitheron.hammercore.client.utils.IImagePreprocessor;
import java.io.File;

public class GifDecoder
{
    public static GLGifInfo decodeGifIntoVideoMem(final File gif, final IImagePreprocessor... proc) throws IOException {
        return decodeGifIntoVideoMem(gif.toURI().toURL(), proc);
    }
    
    public static GLGifInfo decodeGifIntoVideoMem(final URL gif, final IImagePreprocessor... proc) throws IOException {
        return decodeGifIntoVideoMem(gif.openStream(), proc);
    }
    
    public static GLGifInfo decodeGifIntoVideoMem(final InputStream gif, final IImagePreprocessor... proc) throws IOException {
        final TwoTuple<ImageFrame[], int[]> info = readGIF(gif);
        final ImageFrame[] frames = info.get1();
        final ResourceLocation[] gl = new ResourceLocation[frames.length];
        for (int i = 0; i < gl.length; ++i) {
            final int fid = i;
            final ResourceLocation rl = new ResourceLocation("hammercore", "gifs/" + Integer.toHexString(gif.hashCode()) + "-" + i + ".png");
            BufferedImage cap = frames[fid].getImage();
            for (final IImagePreprocessor p : proc) {
                cap = p.process(cap);
            }
            final BufferedImage fimg = cap;
            Minecraft.func_71410_x().func_152343_a(() -> TexLocUploader.upload(rl, fimg));
            TexLocUploader.cleanupAfterLogoff(rl, new Runnable[0]);
            gl[i] = rl;
        }
        return new GLGifInfo(gl, frames[0].getImage().getWidth(), frames[0].getImage().getHeight(), info.get2());
    }
    
    private static TwoTuple<ImageFrame[], int[]> readGIF(final InputStream in) throws IOException {
        final ImageReader reader = ImageIO.getImageReadersByFormatName("gif").next();
        final ImageInputStream stream = ImageIO.createImageInputStream(in);
        reader.setInput(stream);
        final ArrayList<ImageFrame> frames = new ArrayList<ImageFrame>(2);
        final IntList delays = (IntList)new IntArrayList(2);
        int width = -1;
        int height = -1;
        final IIOMetadata metadata = reader.getStreamMetadata();
        if (metadata != null) {
            final IIOMetadataNode globalRoot = (IIOMetadataNode)metadata.getAsTree(metadata.getNativeMetadataFormatName());
            final NodeList globalScreenDescriptor = globalRoot.getElementsByTagName("LogicalScreenDescriptor");
            if (globalScreenDescriptor != null && globalScreenDescriptor.getLength() > 0) {
                final IIOMetadataNode screenDescriptor = (IIOMetadataNode)globalScreenDescriptor.item(0);
                if (screenDescriptor != null) {
                    width = Integer.parseInt(screenDescriptor.getAttribute("logicalScreenWidth"));
                    height = Integer.parseInt(screenDescriptor.getAttribute("logicalScreenHeight"));
                }
            }
        }
        BufferedImage master = null;
        Graphics2D masterGraphics = null;
        int frameIndex = 0;
        while (true) {
            BufferedImage image;
            try {
                image = reader.read(frameIndex);
            }
            catch (final IndexOutOfBoundsException io) {
                break;
            }
            if (width == -1 || height == -1) {
                width = image.getWidth();
                height = image.getHeight();
            }
            final IIOMetadataNode root = (IIOMetadataNode)reader.getImageMetadata(frameIndex).getAsTree("javax_imageio_gif_image_1.0");
            final IIOMetadataNode gce = (IIOMetadataNode)root.getElementsByTagName("GraphicControlExtension").item(0);
            int delay = 1;
            try {
                delay = Integer.parseInt(gce.getAttribute("delayTime"));
            }
            catch (final Throwable err) {
                err.printStackTrace();
            }
            final String disposal = gce.getAttribute("disposalMethod");
            int x = 0;
            int y = 0;
            if (master == null) {
                master = new BufferedImage(width, height, 2);
                masterGraphics = master.createGraphics();
                masterGraphics.setBackground(new Color(0, 0, 0, 0));
            }
            else {
                final NodeList children = root.getChildNodes();
                for (int nodeIndex = 0; nodeIndex < children.getLength(); ++nodeIndex) {
                    final Node nodeItem = children.item(nodeIndex);
                    if (nodeItem.getNodeName().equals("ImageDescriptor")) {
                        final NamedNodeMap map = nodeItem.getAttributes();
                        x = Integer.valueOf(map.getNamedItem("imageLeftPosition").getNodeValue());
                        y = Integer.valueOf(map.getNamedItem("imageTopPosition").getNodeValue());
                    }
                }
            }
            masterGraphics.drawImage(image, x, y, null);
            final BufferedImage copy = new BufferedImage(master.getColorModel(), master.copyData(null), master.isAlphaPremultiplied(), null);
            frames.add(new ImageFrame(copy, disposal));
            delays.add(delay);
            if (disposal.equals("restoreToPrevious")) {
                BufferedImage from = null;
                for (int i = frameIndex - 1; i >= 0; --i) {
                    if (!frames.get(i).getDisposal().equals("restoreToPrevious") || frameIndex == 0) {
                        from = frames.get(i).getImage();
                        break;
                    }
                }
                master = new BufferedImage(from.getColorModel(), from.copyData(null), from.isAlphaPremultiplied(), null);
                masterGraphics = master.createGraphics();
                masterGraphics.setBackground(new Color(0, 0, 0, 0));
            }
            else if (disposal.equals("restoreToBackgroundColor")) {
                masterGraphics.clearRect(x, y, image.getWidth(), image.getHeight());
            }
            ++frameIndex;
        }
        reader.dispose();
        return new TwoTuple<ImageFrame[], int[]>(frames.toArray(new ImageFrame[frames.size()]), delays.toIntArray());
    }
    
    private static class ImageFrame
    {
        private final BufferedImage image;
        private final String disposal;
        
        public ImageFrame(final BufferedImage image, final String disposal) {
            this.image = image;
            this.disposal = disposal;
        }
        
        public BufferedImage getImage() {
            return this.image;
        }
        
        public String getDisposal() {
            return this.disposal;
        }
    }
}

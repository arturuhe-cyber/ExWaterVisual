package com.exwater.client.util;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class RenderUtils {
    private RenderUtils() {}

    public static void drawLine(VertexConsumer consumer, Matrix4f matrix, Vec3d start, Vec3d end, int color) {
        float a = ((color >>> 24) & 255) / 255f;
        if (a == 0) a = 1;
        float r = ((color >>> 16) & 255) / 255f;
        float g = ((color >>> 8) & 255) / 255f;
        float b = (color & 255) / 255f;
        Vector3f s = new Vector3f((float) start.x, (float) start.y, (float) start.z);
        Vector3f e = new Vector3f((float) end.x, (float) end.y, (float) end.z);
        consumer.vertex(matrix, s.x, s.y, s.z).color((int) (r * 255), (int) (g * 255), (int) (b * 255), (int) (a * 255));
        consumer.vertex(matrix, e.x, e.y, e.z).color((int) (r * 255), (int) (g * 255), (int) (b * 255), (int) (a * 255));
    }

    public static int hexToARGB(String hex) {
        String value = hex.replace("#", "");
        if (value.length() == 6) value = "FF" + value;
        return (int) Long.parseLong(value, 16);
    }
}

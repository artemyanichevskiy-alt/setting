#version 150

#moj_import <fog.glsl>

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV2;
in vec3 Normal;

uniform sampler2D Sampler2;

uniform mat4 ModelViewMat;
uniform mat4 ProjMat;
uniform vec3 ChunkOffset;
uniform int FogShape;
uniform vec4 WaveParams; // x = height, y = phase, z = enabled
uniform vec3 WaveCam;    // camera position modulo 1024

out float vertexDistance;
out vec4 vertexColor;
out vec2 texCoord0;
out vec4 normal;

const float TAU = 6.2831853;

void main() {
    vec3 pos = Position + ChunkOffset;
    float shade = 1.0;

    // water vertices are marked by the mod with alpha ~ 0.996, only surface vertices are moved
    if (WaveParams.z > 0.5 && abs(Color.a - 0.996) < 0.003 && fract(Position.y) > 0.3) {
        vec3 w = pos + WaveCam;
        float p = WaveParams.y;
        float h = 0.5 * sin(TAU * (38.0 * w.x + 17.0 * w.z) / 1024.0 + p)
                + 0.3 * sin(TAU * (-30.0 * w.x + 52.0 * w.z) / 1024.0 + 2.0 * p + 1.3)
                + 0.2 * sin(TAU * (14.0 * w.x - 65.0 * w.z) / 1024.0 + 3.0 * p + 2.1)
                + 0.1 * sin(TAU * (90.0 * w.x + 40.0 * w.z) / 1024.0 + 4.0 * p + 0.7);
        pos.y += h * WaveParams.x * 0.35;
        shade = 1.0 + h * 0.12 * clamp(WaveParams.x, 0.0, 2.0);
    }

    gl_Position = ProjMat * ModelViewMat * vec4(pos, 1.0);

    vertexDistance = fog_distance(ModelViewMat, pos, FogShape);
    vertexColor = Color * texelFetch(Sampler2, UV2 / 16, 0);
    vertexColor.rgb *= shade;
    texCoord0 = UV0;
    normal = ProjMat * ModelViewMat * vec4(Normal, 0.0);
}

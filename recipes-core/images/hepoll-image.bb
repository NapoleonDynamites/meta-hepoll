DESCRIPTION = "Minimal image with terminal, Wi-Fi, and hardware interfaces"
LICENSE = "MIT"

# Базируемся на core-image-minimal
require recipes-core/images/core-image-minimal.bb


# Убираем лишнее (Chromium, Weston, GStreamer и т.д.)
IMAGE_INSTALL:remove = " \
    chromium-ozone-wayland \
    glmark2 \
    weston \
    pulseaudio \
    bluez5 \
    gstreamer1.0* \
    gtk+3* \
    vim \
"


DESCRIPTION = "Custom image for hepoll"
LICENSE = "MIT"

DISTRO_FEATURES:append = " opengl egl eglfs kms gbm linuxfb"
require recipes-core/images/core-image-minimal.bb

IMAGE_INSTALL:remove = " \
    weston weston-init weston-examples \
    wayland \
    systemd
    glmark2 \
    bluez5 \
    faad2 mpg123 \
    gstreamer1.0 gstreamer1.0-plugins-base gstreamer1.0-plugins-bad gstreamer1.0-plugins-good gstreamer1.0-rockchip \
    rockchip-rkaiq-server rockchip-rkaiq-iqfiles \
    rockchip-alsa-config pulseaudio-server alsa-plugins-pulseaudio-conf \
    chromium-ozone-wayland \
    libv4l v4l-rkmpp \
    iw wpa-supplicant rkwifibt-firmware-aic8800d80-usb \
"

IMAGE_INSTALL:append = " \
    qtbase \
    qtbase-plugins \
    qtdeclarative \
    qtdeclarative-qmlplugins \
    qtquickcontrols2 \
    qtquickcontrols2-qmlplugins \
    mesa \
    libdrm \
    fontconfig \
    ttf-dejavu-common \
    ttf-dejavu-sans \
    ttf-dejavu-sans-mono \
    hepoll-app \
    hepoll-init \
"

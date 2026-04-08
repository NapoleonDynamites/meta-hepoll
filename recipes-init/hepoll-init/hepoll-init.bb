SUMMARY = "Setup eglfs_kms.json and autostart hepoll-app"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${THISDIR}/LICENSE;md5=316945b97ca66d37be186f90c9b00215"

SRC_URI = "file://eglfs_kms.json \
           file://S99hepoll"

S = "${WORKDIR}"

do_install() {
    install -d ${D}/etc
    install -m 0644 ${WORKDIR}/eglfs_kms.json ${D}/etc/eglfs_kms.json

    install -d ${D}/etc/init.d
    install -m 0755 ${WORKDIR}/S99hepoll ${D}/etc/init.d/S99hepoll
}

FILES_${PN} += "/etc/eglfs_kms.json /etc/init.d/S99hepoll"

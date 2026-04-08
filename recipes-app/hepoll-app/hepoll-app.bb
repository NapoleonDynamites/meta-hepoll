DESCRIPTION = "Hepoll Qt Embedded App"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${THISDIR}/LICENSE;md5=86ab5b5e3923e4a4efa4d2591846a2b0" 

SRC_URI = "git://github.com/NapoleonDynamites/HEPOLL-APP.git;protocol=https;branch=master"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

inherit cmake cmake_qt5

DEPENDS += "qtbase qtdeclarative qtquickcontrols2"

EXTRA_OECMAKE += " \
    -DCMAKE_PREFIX_PATH=${STAGING_DIR_TARGET}/usr/lib/cmake/Qt5 \
"

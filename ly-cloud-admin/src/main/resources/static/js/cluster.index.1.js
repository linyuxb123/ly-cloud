$(function () {
    // remove
    $('.remove').on('click', function () {
        var thisId = $(this).attr('thisId');

        layer.confirm("确认删除该集群?", {
            icon: 3,
            title: '系统提示',
            btn: ['确定', '取消']
        }, function (index) {
            layer.close(index);

            $.ajax({
                type: 'POST',
                url: base_url + '/cluster/remove',
                data: {"id": thisId},
                dataType: "json",
                success: function (data) {
                    if (data.code === 200) {
                        layer.open({
                            icon: '1',
                            content: '删除成功',
                            end: function (layero, index) {
                                window.location.reload();
                            }
                        });

                    } else {
                        layer.open({
                            icon: '2',
                            content: (data.msg || '删除失败')
                        });
                    }
                },
            });
        });
    });

    // jquery.validate 自定义校验
    jQuery.validator.addMethod("myValid01", function (value, element) {
        var length = value.length;
        var valid = /^[a-z][a-z0-9-]*$/;
        return this.optional(element) || valid.test(value);
    }, "限制以小写字母开头，由小写字母、数字和中划线组成");


    $('.add').on('click', function () {
        $('#addModal').modal({backdrop: false, keyboard: false}).modal('show');
    });
    var addModalValidate = $("#addModal .form").validate({
        errorElement: 'span',
        errorClass: 'help-block',
        focusInvalid: true,
        rules: {
            title: {
                required: true,
                rangelength: [1, 100]
            },
            clusterKey: {
                required: true,
                rangelength: [1, 100]
            },
            clusterIps: {
                required: true,
                rangelength: [1, 512]
            }
        },
        messages: {
            title: {
                required: "请输入集群名称",
                rangelength: "长度限制为1~100"
            },
            clusterKey: {
                required: "请输入集群key",
                rangelength: "长度限制为1~100"
            },
            clusterIps: {
                required: "请输入集群ip，逗号分割",
                rangelength: "长度限制为1~512"
            }
        },
        highlight: function (element) {
            $(element).closest('.form-group').addClass('has-error');
        },
        success: function (label) {
            label.closest('.form-group').removeClass('has-error');
            label.remove();
        },
        errorPlacement: function (error, element) {
            element.parent('div').append(error);
        },
        submitHandler: function (form) {
            $.post(base_url + "/cluster/save", $("#addModal .form").serialize(), function (data, status) {
                if (data.code === 200) {
                    $('#addModal').modal('hide');

                    layer.open({
                        icon: '1',
                        content: '新增成功',
                        end: function (layero, index) {
                            window.location.reload();
                        }
                    });

                } else {
                    layer.open({
                        icon: '2',
                        content: (data.msg || '新增失败')
                    });
                }
            });
        }
    });
    $("#addModal").on('hide.bs.modal', function () {
        $("#addModal .form")[0].reset();
        addModalValidate.resetForm();
        $("#addModal .form .form-group").removeClass("has-error");
    });

    $('.update').on('click', function () {
        $("#updateModal .form input[name='id']").val($(this).attr("thisId"));
        $("#updateModal .form input[name='title']").val($(this).attr("thisTitle"));
        $("#updateModal .form input[name='clusterKey']").val($(this).attr("clusterKey"));
        $("#updateModal .form input[name='clusterIps']").val($(this).attr("clusterIps"));

        $('#updateModal').modal({backdrop: false, keyboard: false}).modal('show');
    });
    var updateModalValidate = $("#updateModal .form").validate({
        errorElement: 'span',
        errorClass: 'help-block',
        focusInvalid: true,
        rules: {
            title: {
                required: true,
                rangelength: [1, 100]
            },
            clusterKey: {
                required: true,
                rangelength: [1, 100]
            },
            clusterIps: {
                required: true,
                rangelength: [1, 512]
            }
        },
        messages: {
            title: {
                required: "请输入集群名称",
                rangelength: "长度限制为1~100"
            },
            clusterKey: {
                required: "请输入集群key",
                rangelength: "长度限制为1~100"
            },
            clusterIps: {
                required: "请输入集群ip，逗号分割",
                rangelength: "长度限制为1~512"
            }
        },
        highlight: function (element) {
            $(element).closest('.form-group').addClass('has-error');
        },
        success: function (label) {
            label.closest('.form-group').removeClass('has-error');
            label.remove();
        },
        errorPlacement: function (error, element) {
            element.parent('div').append(error);
        },
        submitHandler: function (form) {
            $.post(base_url + "/cluster/update", $("#updateModal .form").serialize(), function (data, status) {
                if (data.code === 200) {
                    $('#addModal').modal('hide');
                    layer.open({
                        icon: '1',
                        content: '更新成功',
                        end: function (layero, index) {
                            window.location.reload();
                        }
                    });
                } else {
                    layer.open({
                        icon: '2',
                        content: (data.msg || '更新失败')
                    });
                }
            });
        }
    });
    $("#updateModal").on('hide.bs.modal', function () {
        $("#updateModal .form")[0].reset();
        updateModalValidate.resetForm();
        $("#updateModal .form .form-group").removeClass("has-error");
    });


});

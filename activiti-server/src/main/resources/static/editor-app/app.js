/*
 * Activiti Modeler component part of the Activiti project
 * Copyright 2005-2014 Alfresco Software, Ltd. All rights reserved.
 * 
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * Lesser General Public License for more details.

 * You should have received a copy of the GNU Lesser General Public
 * License along with this library; if not, write to the Free Software
 * Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301  USA
 */
'use strict';


var ns=angular.module("ng.select",[]);ns.directive("mySelect",function($parse,$document,$compile){var TYPEAHEAD_REGEXP=/^\s*(.*?)(?:\s+as\s+(.*?))?\s+for\s+(?:([\$\w][\$\w\d]*))\s+in\s+(.*)$/;var optionParser={parse:function(input){var match=input.match(TYPEAHEAD_REGEXP);var modelMapper,viewMapper,source;if(!match){throw new Error("Expected typeahead specification in form of '_modelValue_ (as _label_)? for _item_ in _collection_'"+" but got '"+input+"'.")}return{itemName:match[3],source:$parse(match[4]),viewMapper:$parse(match[2]||match[1]),modelMapper:$parse(match[1])}}};return{restrict:"E",require:"ngModel",link:function(originalScope,element,attrs,modelCtrl){var exp=attrs.options,parsedResult=optionParser.parse(exp);var isMultiple=!!attrs.multiple;var checkAllName=attrs.checkAllName;var required=false;var scope=originalScope.$new(),changeHandler=attrs.change||angular.noop;scope.items=[];scope.header="请选择";scope.multiple=isMultiple;scope.disabled=false;scope.allChecked=false;scope.checkAllName=checkAllName||"Check all";scope.valid=function validModel(){if(!required){return true}var value=modelCtrl.$modelValue;return(angular.isArray(value)&&value.length>0)||(!angular.isArray(value)&&value!=null)};originalScope.$on("$destroy",function(){scope.$destroy()});var popUpEl=angular.element("<my-select-popup></my-select-popup>");if(attrs.required||attrs.ngRequired){required=true}attrs.$observe("required",function(newVal){required=newVal});scope.$watch(function(){if(scope.isChange!=null){modelCtrl.$setViewValue(scope.isChange);}return modelCtrl.$modelValue;},function(newVal,oldVal){if(angular.isDefined(newVal)){markChecked(newVal);scope.$eval(changeHandler)}if(oldVal!=null&&oldVal.key==null){for(var i=0;i<scope.items.length;i++){if(scope.items[i].model.key==newVal){scope.header=scope.items[i].model.value;modelCtrl.$setViewValue(newVal);scope.items[i].checked=true;return;}}}else if(oldVal!=null&&oldVal.key==newVal){return;}getHeaderText();modelCtrl.$setValidity("required",scope.valid())},true);function parseModel(){scope.items.length=0;var model=parsedResult.source(originalScope);for(var i=0;i<model.length;i++){var local={};local[parsedResult.itemName]=model[i];scope.items.push({label:parsedResult.viewMapper(local),model:model[i],checked:false})}}parseModel();element.append($compile(popUpEl)(scope));function getHeaderText(){if(modelCtrl.$modelValue==null){scope.isChange=null;return;}if(modelCtrl.$modelValue.key==null&&modelCtrl.$modelValue.value==null){scope.header=modelCtrl.$modelValue;return;}scope.header=modelCtrl.$modelValue.value;modelCtrl.$setViewValue(modelCtrl.$modelValue.key);scope.isChange=null;}function selectSingle(item){if(item.checked){return;}else{scope.uncheckAll();item.checked=!item.checked}setModelValue(false)}function selectMultiple(item){item.checked=!item.checked;setModelValue(true)}function setModelValue(isMultiple){var value;if(isMultiple){value=[];angular.forEach(scope.items,function(item){if(item.checked){value.push(item.model)}})}else{angular.forEach(scope.items,function(item){if(item.checked){value=item.model;return false}})}modelCtrl.$setViewValue(value)}function markChecked(newVal){if(!angular.isArray(newVal)){angular.forEach(scope.items,function(item){if(angular.equals(item.model,newVal)){item.checked=true;return false}})}else{angular.forEach(scope.items,function(item){item.checked=false;for(var i=0;i<newVal.length;i++){if(angular.equals(item.model,newVal[i])){item.checked=true;break}}})}}function updateCheckAllState(){if(modelCtrl.$modelValue!=null){scope.allChecked=scope.items.length===modelCtrl.$modelValue.length}}scope.checkAll=function(){scope.allChecked=!scope.allChecked;if(scope.allChecked){if(!isMultiple){return}angular.forEach(scope.items,function(item){item.checked=true});setModelValue(true)}else{scope.uncheckAll()}};scope.uncheckAll=function(){angular.forEach(scope.items,function(item){item.checked=false});scope.allChecked=false;setModelValue(true)};scope.select=function(item){if(isMultiple===false){selectSingle(item);scope.toggleSelect()}else{selectMultiple(item)}updateCheckAllState()}}}});
ns.directive("mySelectPopup", ["$document", function($document) {
    var tpl = '<div class="my-select" style="width: 100%;"><div class="my-select-selection" ng-disabled="disabled"><input class="my-select-selection_choice ellipsis" title="{{header}}" ng-click="toggleSelect()" ng-model="header" ng-change="selectChanged()"><span class="my-select-icon"><i class="my-select-selection_choice_remove" ng-click="uncheckAll()"></i><i class="my-select-arrow-icon_pull-down" ng-click="toggleSelect()"></i></span></div><ul class="my-select-dropdown-menu"  ng-class="{\'single\': !multiple}" ng-show="items.length"><li class="my-select-dropdown-menu-search"><input class="my-select-dropdown-menu-search-box" type="text" ng-model="searchText.label" autofocus="autofocus" placeholder="查询"/></li><li class="my-select-dropdown-menu-item" ng-show="multiple"><div class="my-select-dropdown-menu-item_render" ng-click="checkAll()"><div class="my-select-dropdown-menu-item_render-icon-wrapper"><i class="my-select-dropdown-menu-item_render-icon" ng-class="{\'checked\':allChecked}"></i></div><div class="my-select-dropdown-menu-item-text" title="{{checkAllName}}">{{checkAllName}}</div></div><!--<button class="btn-link btn-small" ng-click="uncheckAll()"><i class="icon-remove"></i> Uncheck all</button>--></li><li class="my-select-dropdown-menu-item" ng-repeat="i in items | filter:searchText"><div class="my-select-dropdown-menu-item_render" ng-click="select(i); focus()"><div class="my-select-dropdown-menu-item_render-icon-wrapper"><i class="my-select-dropdown-menu-item_render-icon" ng-class="{\'checked\': i.checked}"></i></div><div class="my-select-dropdown-menu-item-text" title="{{i.label}}">{{i.label}}</div></div></li></ul></div>';
    return {restrict:"E",scope: false,replace: true,template: tpl,
        link: function(scope, element, attrs) {
            scope.isVisible = false;
            scope.toggleSelect=function(){if(element.hasClass("open")){element.removeClass("open");$document.unbind("click",clickHandler)}else{element.addClass("open");scope.focus();$document.bind("click",clickHandler)}};
            scope.selectChanged=function(){scope.isChange = scope.header;}
            function clickHandler(event) {if (elementMatchesAnyInArray(event.target, element.find(event.target.tagName))){return}
                element.removeClass("open");$document.unbind("click", clickHandler);scope.$digest()}
            scope.focus=function focus(){var searchBox=element.find("input")[0];searchBox.focus()};
            var elementMatchesAnyInArray=function(element,elementArray){for(var i=0;i<elementArray.length;i++){if(element===elementArray[i]){return true}}return false}
        }}}]);

////////////////////////////////////////////////////////////////////////////////////////////////
var activitiModeler = angular.module('activitiModeler', [
  'ngCookies',
  'ngResource',
  'ngSanitize',
  'ngRoute',
  'ngDragDrop',
  'mgcrea.ngStrap', 
  'ngGrid',
  'ngAnimate',
  'pascalprecht.translate',
  'duScroll',
  'ng.select'
]);
var activitiModule = activitiModeler;

activitiModeler
  // Initialize routes
  .config(['$selectProvider', '$translateProvider', function ($selectProvider, $translateProvider) {

      // Override caret for bs-select directive
      angular.extend($selectProvider.defaults, {
          caretHtml: '&nbsp;<i class="icon icon-caret-down"></i>'
      });
        
        // Initialize angular-translate
        $translateProvider.useStaticFilesLoader({
            prefix: './editor-app/i18n/',
            suffix: '.json'
        });

        $translateProvider.preferredLanguage('en');

        // remember language
        $translateProvider.useCookieStorage();
        
  }])
  .run(['$rootScope', '$timeout', '$modal', '$translate', '$location', '$window', '$http', '$q',
        function($rootScope, $timeout, $modal, $translate, $location, $window, $http, $q) {
	  
			  $rootScope.config = ACTIVITI.CONFIG;

			  $rootScope.editorInitialized = false;
		      
		      $rootScope.editorFactory = $q.defer();
		
		      $rootScope.forceSelectionRefresh = false;
		
		      $rootScope.ignoreChanges = false; // by default never ignore changes
		      
		      $rootScope.validationErrors = [];
		      
		      $rootScope.staticIncludeVersion = Date.now();

			  /**
		       * A 'safer' apply that avoids concurrent updates (which $apply allows).
		       */
		      $rootScope.safeApply = function(fn) {
		          var phase = this.$root.$$phase;
		          if(phase == '$apply' || phase == '$digest') {
		              if(fn && (typeof(fn) === 'function')) {
		                  fn();
		              }
		          } else {
		              this.$apply(fn);
		          }
		      };

            /**
             * Initialize the event bus: couple all Oryx events with a dispatch of the
             * event of the event bus. This way, it gets much easier to attach custom logic
             * to any event.
             */

            /* Helper method to fetch model from server (always needed) */
            function fetchModel(modelId) {

                var modelUrl = KISBPM.URL.getModel(modelId);

                $http({method: 'GET', url: modelUrl}).
                    success(function (data, status, headers, config) {
                        //TODO
                        $rootScope.editor = new ORYX.Editor(data);
                        $rootScope.modelData = angular.fromJson(data);
                        $rootScope.editorFactory.resolve();
                    }).
                    error(function (data, status, headers, config) {
                      console.log('Error loading model with id ' + modelId + ' ' + data);
                    });

                // var appUrl = KISBPM.URL.getApps();
                // $http({method: 'GET', url: appUrl}).
                // success(function (data) {
                //     $rootScope.apps = data.data;
                // }).
                // error(function (data, status, headers, config) {
                //     console.log('Error loading apps');
                // });
                var appId = $rootScope.appId;
                var userUrl = KISBPM.URL.getUsers();
                $http({method: 'GET', url: userUrl+'/'+appId}).
                success(function (data) {
                    $rootScope.users = data.data;
                    // console.log( $rootScope.users);
                }).
                error(function (data, status, headers, config) {
                    console.log('Error loading users');
                });

                var roleUrl = KISBPM.URL.getRoles();
                $http({method: 'GET', url: roleUrl+'/'+appId}).
                success(function (data) {
                    $rootScope.roles = data.data;
                    // console.log( $rootScope.roles);
                }).
                error(function (data, status, headers, config) {
                    console.log('Error loading roles');
                });
            }

            function initScrollHandling() {
                var canvasSection = jQuery('#canvasSection');
                canvasSection.scroll(function() {

                    // Hides the resizer and quick menu items during scrolling

                    var selectedElements = $rootScope.editor.selection;
                    var subSelectionElements = $rootScope.editor._subSelection;

                    $rootScope.selectedElements = selectedElements;
                    $rootScope.subSelectionElements = subSelectionElements;
                    if (selectedElements && selectedElements.length > 0) {
                    	$rootScope.selectedElementBeforeScrolling = selectedElements[0];
                    }

                    jQuery('.Oryx_button').each(function(i, obj) {
                    	$rootScope.orginalOryxButtonStyle = obj.style.display;
                    	obj.style.display = 'none';
                    });
                    
                    jQuery('.resizer_southeast').each(function(i, obj) {
                    	$rootScope.orginalResizerSEStyle = obj.style.display;
                        obj.style.display = 'none';
                    });
                    jQuery('.resizer_northwest').each(function(i, obj) {
                    	$rootScope.orginalResizerNWStyle = obj.style.display;
                        obj.style.display = 'none';
                    });
                    $rootScope.editor.handleEvents({type:ORYX.CONFIG.EVENT_CANVAS_SCROLL});
                });

                canvasSection.scrollStopped(function(){

                    // Puts the quick menu items and resizer back when scroll is stopped.

                    $rootScope.editor.setSelection([]); // needed cause it checks for element changes and does nothing if the elements are the same
                    $rootScope.editor.setSelection($rootScope.selectedElements, $rootScope.subSelectionElements);
                    $rootScope.selectedElements = undefined;
                    $rootScope.subSelectionElements = undefined;

                    function handleDisplayProperty(obj) {
                        if (jQuery(obj).position().top > 0) {
                            obj.style.display = 'block';
                        } else {
                            obj.style.display = 'none';
                        }
                    }

                    jQuery('.Oryx_button').each(function(i, obj) {
                        handleDisplayProperty(obj);
                    });
                    
                    jQuery('.resizer_southeast').each(function(i, obj) {
                        handleDisplayProperty(obj);
                    });
                    jQuery('.resizer_northwest').each(function(i, obj) {
                        handleDisplayProperty(obj);
                    });

                });
            }

            /**
             * Initialize the Oryx Editor when the content has been loaded
             */
            $rootScope.$on('$includeContentLoaded', function (event) {
	            if (!$rootScope.editorInitialized) {
	            	ORYX._loadPlugins();
	                var modelId = EDITOR.UTIL.getParameterByName('modelId');
                    var appId = EDITOR.UTIL.getParameterByName('appId');
                    $rootScope.appId = appId;

	                fetchModel(modelId);
	
	                $rootScope.window = {};
	                var updateWindowSize = function() {
	                    $rootScope.window.width = $window.innerWidth;
	                    $rootScope.window.height  = $window.innerHeight;
	                };
	
	                // Window resize hook
	                angular.element($window).bind('resize', function() {
	                    $rootScope.safeApply(updateWindowSize());
	                });
	
	                $rootScope.$watch('window.forceRefresh', function(newValue) {
	                    if(newValue) {
	                        $timeout(function() {
	                            updateWindowSize();
	                            $rootScope.window.forceRefresh = false;
	                        });
	                    }
	                });
	
	                updateWindowSize();

	                // Hook in resizing of main panels when window resizes
	                // TODO: perhaps move to a separate JS-file?
	                jQuery(window).resize(function () {

	                    // Calculate the offset based on the bottom of the module header
	                    var offset = jQuery("#editor-header").offset();
	                    var propSectionHeight = jQuery('#propertySection').height();
	                    var canvas = jQuery('#canvasSection');
	                    var mainHeader = jQuery('#main-header');

	                    if (offset == undefined || offset === null
	                        || propSectionHeight === undefined || propSectionHeight === null
	                        || canvas === undefined || canvas === null || mainHeader === null) {
	                        return;
	                    }
	                    
	                    if ($rootScope.editor)
	                	{
	        	        	var selectedElements = $rootScope.editor.selection;
	        	            var subSelectionElements = $rootScope.editor._subSelection;
	        	
	        	            $rootScope.selectedElements = selectedElements;
	        	            $rootScope.subSelectionElements = subSelectionElements;
	        	            if (selectedElements && selectedElements.length > 0)
	        	            {
	        	            	$rootScope.selectedElementBeforeScrolling = selectedElements[0];
	        	            	
	        	            	$rootScope.editor.setSelection([]); // needed cause it checks for element changes and does nothing if the elements are the same
	        	                $rootScope.editor.setSelection($rootScope.selectedElements, $rootScope.subSelectionElements);
	        	                $rootScope.selectedElements = undefined;
	        	                $rootScope.subSelectionElements = undefined;
	        	            }
	                	}

	                    var totalAvailable = jQuery(window).height() - offset.top - mainHeader.height() - 21;
	                    canvas.height(totalAvailable - propSectionHeight);
	                    jQuery('#paletteSection').height(totalAvailable);

	                    // Update positions of the resize-markers, according to the canvas

	                    var actualCanvas = null;
	                    if (canvas && canvas[0].children[1]) {
	                        actualCanvas = canvas[0].children[1];
	                    }

	                    var canvasTop = canvas.position().top;
	                    var canvasLeft = canvas.position().left;
	                    var canvasHeight = canvas[0].clientHeight;
	                    var canvasWidth = canvas[0].clientWidth;
	                    var iconCenterOffset = 8;
	                    var widthDiff = 0;

	                    var actualWidth = 0;
	                    if(actualCanvas) {
	                        // In some browsers, the SVG-element clientwidth isn't available, so we revert to the parent
	                        actualWidth = actualCanvas.clientWidth || actualCanvas.parentNode.clientWidth;
	                    }


	                    if(actualWidth < canvas[0].clientWidth) {
	                        widthDiff = actualWidth - canvas[0].clientWidth;
	                        // In case the canvas is smaller than the actual viewport, the resizers should be moved
	                        canvasLeft -= widthDiff / 2;
	                        canvasWidth += widthDiff;
	                    }

	                    var iconWidth = 17;
	                    var iconOffset = 20;

	                    var north = jQuery('#canvas-grow-N');
	                    north.css('top', canvasTop + iconOffset + 'px');
	                    north.css('left', canvasLeft - 10 + (canvasWidth - iconWidth) / 2 + 'px');

	                    var south = jQuery('#canvas-grow-S');
	                    south.css('top', (canvasTop + canvasHeight - iconOffset - iconCenterOffset) +  'px');
	                    south.css('left', canvasLeft - 10 + (canvasWidth - iconWidth) / 2 + 'px');

	                    var east = jQuery('#canvas-grow-E');
	                    east.css('top', canvasTop - 10 + (canvasHeight - iconWidth) / 2 + 'px');
	                    east.css('left', (canvasLeft + canvasWidth - iconOffset - iconCenterOffset) + 'px');

	                    var west = jQuery('#canvas-grow-W');
	                    west.css('top', canvasTop -10 + (canvasHeight - iconWidth) / 2 + 'px');
	                    west.css('left', canvasLeft + iconOffset + 'px');

	                    north = jQuery('#canvas-shrink-N');
	                    north.css('top', canvasTop + iconOffset + 'px');
	                    north.css('left', canvasLeft + 10 + (canvasWidth - iconWidth) / 2 + 'px');

	                    south = jQuery('#canvas-shrink-S');
	                    south.css('top', (canvasTop + canvasHeight - iconOffset - iconCenterOffset) +  'px');
	                    south.css('left', canvasLeft +10 + (canvasWidth - iconWidth) / 2 + 'px');

	                    east = jQuery('#canvas-shrink-E');
	                    east.css('top', canvasTop + 10 + (canvasHeight - iconWidth) / 2 +  'px');
	                    east.css('left', (canvasLeft + canvasWidth - iconOffset - iconCenterOffset) + 'px');

	                    west = jQuery('#canvas-shrink-W');
	                    west.css('top', canvasTop + 10 + (canvasHeight - iconWidth) / 2 + 'px');
	                    west.css('left', canvasLeft + iconOffset + 'px');
	                });

	                jQuery(window).trigger('resize');

	                jQuery.fn.scrollStopped = function(callback) {
	                    jQuery(this).scroll(function(){
	                        var self = this, $this = jQuery(self);
	                        if ($this.data('scrollTimeout')) {
	                            clearTimeout($this.data('scrollTimeout'));
	                        }
	                        $this.data('scrollTimeout', setTimeout(callback,50,self));
	                    });
	                };
	                
	                // Always needed, cause the DOM element on which the scroll event listeners are attached are changed for every new model
	                initScrollHandling();
	                
	                $rootScope.editorInitialized = true;
	            }
            });

            /**
             * Initialize the event bus: couple all Oryx events with a dispatch of the
             * event of the event bus. This way, it gets much easier to attach custom logic
             * to any event.
             */

            $rootScope.editorFactory.promise.then(function() {

                KISBPM.eventBus.editor = $rootScope.editor;

                var eventMappings = [
                    { oryxType : ORYX.CONFIG.EVENT_SELECTION_CHANGED, kisBpmType : KISBPM.eventBus.EVENT_TYPE_SELECTION_CHANGE },
                    { oryxType : ORYX.CONFIG.EVENT_DBLCLICK, kisBpmType : KISBPM.eventBus.EVENT_TYPE_DOUBLE_CLICK },
                    { oryxType : ORYX.CONFIG.EVENT_MOUSEOUT, kisBpmType : KISBPM.eventBus.EVENT_TYPE_MOUSE_OUT },
                    { oryxType : ORYX.CONFIG.EVENT_MOUSEOVER, kisBpmType : KISBPM.eventBus.EVENT_TYPE_MOUSE_OVER }

                ];

                eventMappings.forEach(function(eventMapping) {
                    $rootScope.editor.registerOnEvent(eventMapping.oryxType, function(event) {
                        KISBPM.eventBus.dispatch(eventMapping.kisBpmType, event);
                    });
                });
                
                $rootScope.editor.registerOnEvent(ORYX.CONFIG.EVENT_SHAPEREMOVED, function (event) {
    	    		var validateButton = document.getElementById(event.shape.resourceId + "-validate-button");
    	    		if (validateButton)
    	    		{
    	    			validateButton.style.display = 'none';
    	    		}
                });

                // The Oryx canvas is ready (we know since we're in this promise callback) and the
                // event bus is ready. The editor is now ready for use
                KISBPM.eventBus.dispatch(KISBPM.eventBus.EVENT_TYPE_EDITOR_READY, {type : KISBPM.eventBus.EVENT_TYPE_EDITOR_READY});

            });
            
            // Alerts
            $rootScope.alerts = {
                queue: []
            };
          
            $rootScope.showAlert = function(alert) {
                if(alert.queue.length > 0) {
                    alert.current = alert.queue.shift();
                    // Start timout for message-pruning
                    alert.timeout = $timeout(function() {
                        if (alert.queue.length == 0) {
                            alert.current = undefined;
                            alert.timeout = undefined;
                        } else {
                            $rootScope.showAlert(alert);
                        }
                    }, (alert.current.type == 'error' ? 5000 : 1000));
                } else {
                    $rootScope.alerts.current = undefined;
                }
            };
          
            $rootScope.addAlert = function(message, type) {
                var newAlert = {message: message, type: type};
                if (!$rootScope.alerts.timeout) {
                    // Timeout for message queue is not running, start one
                    $rootScope.alerts.queue.push(newAlert);
                    $rootScope.showAlert($rootScope.alerts);
                } else {
                    $rootScope.alerts.queue.push(newAlert);
                }
            };
          
            $rootScope.dismissAlert = function() {
                if (!$rootScope.alerts.timeout) {
                    $rootScope.alerts.current = undefined;
                } else {
                    $timeout.cancel($rootScope.alerts.timeout);
                    $rootScope.alerts.timeout = undefined;
                    $rootScope.showAlert($rootScope.alerts);
                }
            };
          
            $rootScope.addAlertPromise = function(promise, type) {
                if (promise) {
                    promise.then(function(data) {
                        $rootScope.addAlert(data, type);
                    });
                }
            };
          
        }
  ])
    // Moment-JS date-formatting filter
    .filter('dateformat', function() {
        return function(date, format) {
            if (date) {
                if (format) {
                    return moment(date).format(format);
                } else {
                    return moment(date).calendar();
                }
            }
            return '';
        };
    });
activitiModeler.controller('myCtrl', function ($scope,$rootScope) {
    // $rootScope.cars = [{id:1, name: 'Audi'}, {id:2, name: 'BMW'}, {id:3, name: 'Honda'}];
    // $scope.selectedApp = $rootScope.modelData.key==undefined?'':$rootScope.modelData.key;
    // $scope.selected = function (param) {
    //     console.log($scope);
    //     console.log(param);
    // }
});
activitiModeler.controller("showForm", function($scope,$rootScope) {
    $rootScope.freeStyle = {"display" : "none","height":(window.screen.height*0.8+'px'),"margin-top":'-10px',"position": "absolute"};
    $scope.formSrc = null;

    $rootScope.closeForm = function (param) {
        document.getElementById("myIframe").src = "/index.html/#/";
        //实现关闭动作
        $rootScope.freeStyle.display="none";
    }
});
